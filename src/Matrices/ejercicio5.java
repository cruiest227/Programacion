package Matrices;

public class ejercicio5 {


    static void main(String[] args) {

        int[][] matriz = {{1, 3, 5}, {0, 2, 7}};

        for (int j = 0; j < matriz[0].length; j++) {


            for (int i = 0; i < matriz.length; i++) {

                System.out.print(matriz[i][j] + " ");
            }
        }
    }

}


//break; sirve para cortar un for completo si lo tengo dentro de un if, es decir, corta toda la interacción completa.
//continue; sirve para cortar una interacción concreta. En el caso de un if dentro de un for te corta el if
