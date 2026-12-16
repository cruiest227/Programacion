package Matrices;

public class Ejercicio12 {

    public static void main(String[] args) {

        int[][] m1 = {
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 0},
                {3, 2, 1, 4, 5},
                {9, 5, 8, 6, 7},
                {0, 9, 8, 5, 4}
        };

        int[][] resultado = matrizInvertida(m1);

        if (resultado != null) {
            imprimeMatriz(resultado);
        }
    }

    public static int[][] matrizInvertida(int[][] m2) {

        if (m2 == null || m2.length == 0 ||
                m2.length != m2[0].length) {

            System.out.println("No se invierte la matriz por no ser cuadrada");
            return null;
        }

        int[][] invertida = new int[m2.length][m2[0].length];

        for (int i = 0; i < m2.length; i++) {
            for (int j = 0; j < m2[0].length; j++) {

                invertida[j][i] = m2[i][j];

            }
        }

        return invertida;
    }

    public static void imprimeMatriz(int[][] matriz) {

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%2d ", matriz[i][j]);
            }
            System.out.println();
        }
    }
}
