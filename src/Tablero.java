public class Tablero {
    private char[][] tablero = new char[3][3];

    public Tablero() {
        // Inicializar tablero vacío
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = '-';
            }
        }
    }

    public void mostrar() {
        System.out.println("\n  0 1 2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public boolean esValido(int f, int c) {
        if (f < 0 || f > 2 || c < 0 || c > 2) return false;
        return tablero[f][c] == '-';
    }

    public void ponerFicha(int f, int c, char ficha) {
        tablero[f][c] = ficha;
    }

    public boolean hayVictoria(char ficha) {
        // Revisar filas y columnas
        for (int i = 0; i < 3; i++) {
            if (tablero[i][0] == ficha && tablero[i][1] == ficha && tablero[i][2] == ficha) return true;
            if (tablero[0][i] == ficha && tablero[1][i] == ficha && tablero[2][i] == ficha) return true;
        }
        // Diagonales
        if (tablero[0][0] == ficha && tablero[1][1] == ficha && tablero[2][2] == ficha) return true;
        if (tablero[0][2] == ficha && tablero[1][1] == ficha && tablero[2][0] == ficha) return true;
        return false;
    }

    public boolean estaLleno() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j] == '-') return false;
            }
        }
        return true;
    }
}