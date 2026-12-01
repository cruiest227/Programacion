public class Practicando2 {
    //Ejercicio de buscar el número mayor del array y ordenarlo


    public static int numeroMayor(int[] array) {
        int mayor= array[0];
        for (int i = 0; i < array.length; i++) {    //podemos poner int=1 para evitar comparar el numerp consigo mismo

               if(array[i]>mayor){
                   mayor = array[i];
               }
        }System.out.print("El mayor es " + mayor);
        return mayor;

    }
    public static void main (String[] args){
        int[] array = {8, 2, 3, 9, 1};
        numeroMayor(array);
    }
}

