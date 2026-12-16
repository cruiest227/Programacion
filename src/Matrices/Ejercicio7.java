package Matrices;

public class Ejercicio7 {
    static int[][] matriz1 = {{1, 3}, {2, 3}};
    static int[][] matriz2 = {{1, 3}, {2, 3}};

    static void main(String[] args) {
        boolean iguales= true;
        for (int i = 0; i < matriz1.length;i++) {
            for(int j = 0; j<matriz1[0].length;j++){

               if(matriz1[i][j] != matriz2[i][j]){
                   iguales = false;
               }
            }
        }System.out.print("¿Son iguales? " + iguales);
    }


}


