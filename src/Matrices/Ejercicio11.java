package Matrices;

public class Ejercicio11 {

    int[][] m1 = {{5, 8, 9, 0},
            {4, 7, 5, 2},
            {1, 7, 3, 2}
    };
    int[][] m2 = {
            {2, 3, 7, 1},
            {2, 5, 7, 4},
            {0, 9, 8, 5}
    };

    public static boolean comprobarMatrices(int[][] m1, int[][] m2) {



        if (m1.length != m2[0].length || m1[0].length != m2.length) {
            System.out.println("No son matrices de mismo tamaño"); // Aquí medimos los tamaños de las matrices
            return false;

        }
        for(int i=0; i<m1.length;i++){
            for(int j=0; j<m1[0].length;j++){
                if (m1[i][j] != m2[j][i]) {
                    System.out.println("No son inversas");
                    return false;


                }
            }
        }
        System.out.println("Son inversas");
        return true;
    }

}

