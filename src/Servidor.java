import java.io.*;
import java.net.*;

public class Servidor {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5234); // Puerto de tus ejemplos
            System.out.println("Servidor Tres en Raya iniciado ✅. Esperando jugador 👤...");

            Socket socket = serverSocket.accept();
            System.out.println("Cliente conectado 🛜. Tú eres '❎'.");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));

            Tablero juego = new Tablero();
            boolean fin = false;

            while (!fin) {
                // 1. TURNO SERVIDOR (Juega primero)
                juego.mostrar();
                System.out.println("Tu turno (❎). Introduce fila,columna 🟩(ej: 1,1)🟩:");

                String coordenadas;
                int f = -1, c = -1;

                // Validación (local)
                while(true) {
                    coordenadas = teclado.readLine();
                    try {
                        String[] partes = coordenadas.split(",");
                        f = Integer.parseInt(partes[0].trim());
                        c = Integer.parseInt(partes[1].trim());
                        if (juego.esValido(f, c)) break;
                        else System.out.println("Casilla ocupada o inválida 🟥. Prueba otra vez:");
                    } catch (Exception e) {
                        System.out.println("Formato incorrecto 🟥. Usa: fila,columna");
                    }
                }

                juego.ponerFicha(f, c, 'X');
                out.println(f + "," + c); // ENVIAR al cliente

                if (juego.hayVictoria('X')) {
                    juego.mostrar();
                    System.out.println("🟩¡HAS GANADO!🟩");
                    fin = true;
                    break;
                }
                if (juego.estaLleno()) {
                    juego.mostrar();
                    System.out.println("🟨EMPATE 🟨.");
                    fin = true;
                    break;
                }

                // 2. TURNO CLIENTE (Esperar respuesta)
                System.out.println("Esperando movimiento del rival...");
                String respuesta = in.readLine(); // RECIBIR del cliente

                if (respuesta == null) break; // Si el cliente se desconecta

                String[] partesCli = respuesta.split(",");
                int fCli = Integer.parseInt(partesCli[0].trim());
                int cCli = Integer.parseInt(partesCli[1].trim());

                juego.ponerFicha(fCli, cCli, 'O');

                if (juego.hayVictoria('O')) {
                    juego.mostrar();
                    System.out.println("Has perdido 😩. Ganó el cliente.");
                    fin = true;
                } else if (juego.estaLleno()) {
                    juego.mostrar();
                    System.out.println("EMPATE.");
                    fin = true;
                }
            }

            socket.close();
            serverSocket.close();

        } catch (IOException e) {
            System.out.println("Error en la conexión: " + e.getMessage());
        }
    }
}