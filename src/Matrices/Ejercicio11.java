package Matrices;

public class Ejercicio11 {

    int[][] matriz1 = {{5, 8, 9, 0},
            {4, 7, 5, 2},
            {1, 7, 3, 2}


    };
    int[][] matriz2 = {{2, 3, 7, 1},
            {2, 5, 7, 4},
            {0, 9, 8, 5}
    };



    public static boolean comprobarMatrices(int[][] matriz1, int[][] matriz2) {
        if(matriz1.length!=matriz2[0].length || matriz1[0].length != matriz2.length){
            System.out.println("No son iguales");
            return false;
        }



        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[i].length; j++) {
                if (matriz1[i][j] != matriz2[j][i]){
                    System.out.println("No son inversas");
                    return false;
                }


            }
        }
        System.out.println("Son inversas");
        return true;

    }

}


