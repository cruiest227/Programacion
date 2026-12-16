package Matrices;

public class Ejercicio9 {

    public static void main(String[] args) {
        int[][] m = {
                {1, 3, 5, 6},
                {4, 2, 0, 8},
                {4, 2, 0, 8},
                {1, 3, 5, 6}
        };

        System.out.println(esSimetrica(m));
    }

    public static boolean esSimetrica(int[][] m) {

        for (int i = 0; i < m.length / 2; i++) {                 //Recorre la mitad de las filas
            for (int j = 0; j < m[0].length; j++) {            //Recorre todas las columnas
                if(m[i][j] != m[m.length -1 -i][j]) {          //m[m.length -1 -i][j] para comprobar la fila contraria

                    return false;
                }
            }
        }
        return true;
    }
}
