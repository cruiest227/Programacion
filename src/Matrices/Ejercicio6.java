package Matrices;

public class Ejercicio6 {

    static void main(String[] args){

        int[][] matriz= {{1,3,5},{0,2,7}};

        for(int j= matriz[0].length-1; j>=0;j--){

            for(int i= matriz.length-1;  i>=0;i--){

                System.out.print(matriz[i][j] + "  ");
            }
        }
    }

}
