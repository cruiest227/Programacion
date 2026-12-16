package Matrices;

public class Ejercicio4 {

        public static void main(String[] args) {

            int[][] matriz = {{1, 3, 5}, {0, 2, 7}};

            for (int j = matriz.length - 1; j >= 0; j--) {
                for (int i = matriz[j].length - 1; i >= 0; i--) {

                    System.out.print(matriz[j][i] + " ");
                }
            }
        }
    }
