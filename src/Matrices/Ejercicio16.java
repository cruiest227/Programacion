package Matrices;

public class Ejercicio16 {



        static int[][] matriz = {
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 0},
                {3, 2, 1, 4, 5},
                {9, 5, 8, 6, 7},
                {0, 9, 8, 5, 4}
        };

        static int[][] matrizauxiliar =
                new int[matriz.length][matriz[0].length]; // Creamos la matriz auxiliar

        static int[][] contarPares(int[][] matriz) {

            for (int i = 0; i < matriz.length; i++) {               //Recorre las filas
                for (int j = 0; j < matriz[0].length; j++) {        //Recorre las columnas

                    int cont = 0;

                    for (int x = i - 1; x <= i + 1; x++) {              //Recorre
                        for (int y = j - 1; y <= j + 1; y++) {

                            if (x >= 0 && x < matriz.length &&
                                    y >= 0 && y < matriz[0].length) {

                                if (x != i || y != j) {

                                    if (matriz[x][y] % 2 == 0) {
                                        cont++;
                                    }
                                }
                            }
                        }
                    }

                    matrizauxiliar[i][j] = cont;
                }
            }

            return matrizauxiliar;
        }

        public static void main(String[] args) {

            int[][] resultado = contarPares(matriz);

            for (int i = 0; i < resultado.length; i++) {
                for (int j = 0; j < resultado[0].length; j++) {
                    System.out.print(resultado[i][j] + " ");
                }
                System.out.println();
            }
        }
    }



