package Matrices;

public class ejercicio1 {

    public static void main(String[] args) {

        int[][] matriz = {
                {1, 2, 3},
                {4, -5, 6}

        };
        System.out.println(hayvalornegativo(matriz));

        //Para mostrar por pantalla el resultado que devuelve el método hayvalornegativo(matriz).

    }

    public static boolean hayvalornegativo(int[][] matriz) {

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++)
                if (matriz[i][j] < 0) {
                    return true;
                }
        }
        return false;
    }

}

