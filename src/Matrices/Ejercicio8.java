package Matrices;

public class Ejercicio8 {
    static int[][] matriz1 = {{1, 3}, {2, 3}};
    static int[][] matriz2 = {{1, 3}, {2, 3}};

    //Paso 1:Comprobamos si las matrices son del mismo tamaño.
    static void main(String[] args) {
        boolean iguales = true;
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[0].length; j++) {

                if (matriz1[i][j] != matriz2[i][j]) {
                    iguales = false;
                }
            }
        }
        System.out.print("¿Son iguales? " + iguales);

        //Paso 2:Sumamos las dos matrices por posición y mostramos la matriz3 resultante.
        int total;
        int[][] matriz3 = new int[matriz1.length][matriz1[0].length];

        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[0].length; j++) {
                total = matriz1[i][j] + matriz2[i][j];

                matriz3[i][j] = total;

            }
        }
        System.out.println("La matriz sumada es: ");
        //Paso 3: Mostramos la matriz resultante por pantalla
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[0].length; j++) {

                System.out.print(matriz3[i][j] + " ");

            }System.out.println();
        }



        }
    }


