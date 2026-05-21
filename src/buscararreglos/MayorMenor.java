package buscararreglos;


   public class MayorMenor {
    public static void main(String[] args) {
        int[] numeros = {5, 12, 3, 19, 1, 8};
        
        // Inicializar con el primer elemento
        int max = numeros[0];
        int min = numeros[0];
        
        // Recorrer el arreglo (se puede empezar en 1)
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > max) {
                max = numeros[i];
            } else if (numeros[i] < min) {
                min = numeros[i];
            }
        }
        
        System.out.println("Mayor: " + max);
        System.out.println("Menor: " + min);
    }
}