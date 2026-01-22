import java.io.*;
import java.net.*;

public class Cliente {
    public static void main(String[] args) {
        try {
            // Conexión a localhost (cambiar la IP si es con otro PC)
            Socket socket = new Socket("localhost", 5234);
            System.out.println("Conectado al servidor. Tú eres '🅾️'.");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));

            Tablero juego = new Tablero();
            boolean fin = false;

            while (!fin) {
                // 1. TURNO SERVIDOR (El cliente siempre espera primero)
                System.out.println("Esperando movimiento del servidor...");
                String msgServidor = in.readLine(); // RECIBIR del servidor

                if (msgServidor == null) break;

                String[] partesSrv = msgServidor.split(",");
                int fSrv = Integer.parseInt(partesSrv[0].trim());
                int cSrv = Integer.parseInt(partesSrv[1].trim());

                juego.ponerFicha(fSrv, cSrv, 'X');

                if (juego.hayVictoria('X')) {
                    juego.mostrar();
                    System.out.println("Has perdido 😩. Ganó el servidor.");
                    fin = true;
                    break;
                }
                if (juego.estaLleno()) {
                    juego.mostrar();
                    System.out.println("🟨EMPATE 🟨.");
                    fin = true;
                    break;
                }

                // 2. TURNO CLIENTE (Juega después)
                juego.mostrar();
                System.out.println("Tu turno (🅾️). Introduce fila,columna 🟩(ej: 1,1)🟩:");

                String coordenadas;
                int f = -1, c = -1;

                while(true) {
                    coordenadas = teclado.readLine();
                    try {
                        String[] partes = coordenadas.split(",");
                        f = Integer.parseInt(partes[0].trim());
                        c = Integer.parseInt(partes[1].trim());
                        if (juego.esValido(f, c)) break;
                        else System.out.println("Casilla ocupada o inválida🟥. Prueba otra vez:");
                    } catch (Exception e) {
                        System.out.println("Formato incorrecto🟥. Usa: fila,columna");
                    }
                }

                juego.ponerFicha(f, c, 'O');
                out.println(f + "," + c); // ENVIAR al servidor

                if (juego.hayVictoria('O')) {
                    juego.mostrar();
                    System.out.println("🟩¡HAS GANADO!🟩");
                    fin = true;
                } else if (juego.estaLleno()) {
                    juego.mostrar();
                    System.out.println("🟨EMPATE🟨.");
                    fin = true;
                }
            }

            socket.close();

        } catch (IOException e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }
}