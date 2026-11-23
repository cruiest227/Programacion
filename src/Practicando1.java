public class Practicando1 {

//Ejercicio para ver cuántos números positivos hay en un array

    int[] array = {5, 7, 2, 4, 3, 0};

    public static int contarpositivos(int[] array) {

        int cont = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] > 0) {
                cont++;
            }


        }System.out.println("Hay " + cont + " números positivos");
        return cont;


    }
}