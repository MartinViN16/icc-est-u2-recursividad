public class App {
    public static void main(String[] args) throws Exception {
       // runEjemplo1();
       //runEjemplo2();
       //runEjemplo3();
       runEjemplo4();
    }

    

    private static void runEjemplo4() {
        String text = "radar";
        boolean res = isPalindrome(text, 0, text.length() - 1);
        System.out.println("El texto es plaindromo " + (res ? "Si" : "No"));
    }

    private static boolean isPalindrome(String text, int inicio, int fin) {
        if(inicio >= fin)
            return true;
        if(text.charAt(inicio) != text.charAt(fin))
            return true;
        return isPalindrome(text, inicio + 1, fin - 1);
        
    }



    private static void runEjemplo3() {
        int[] arreglo = new int[] {10, 9, 5, 6, 3, 11, 22, 4}; 
        int indice = 0;
        int max = maximo(arreglo, indice);
        System.out.println("El numero maximo de larreglo es " + max);
    }

    private static int maximo(int[] arreglo, int indice) {
        if(arreglo == null || arreglo.length == 0)
            throw new IllegalAccessError("Arreglo no debe estar vacío");
        if(indice == arreglo.length - 1)
            return arreglo[indice];
        int maxRestante = maximo(arreglo, indice + 1);
        return Math.max(arreglo[indice], maxRestante);
    }
    /*
        Contar los digitos
        Vamos a llamar aun met recusivo
        contarDigitos(numero)
        7351 -> 4
    */
    private static void runEjemplo2() {
        int numero = 7351;
        int resultado = contarDigitos(numero);
        System.out.println("La cantidad de digitos " + numero + "es " + resultado);
    }

    private static int contarDigitos(int numero) {
        if(numero >= 0 && numero < 10)
            return 1;
        return 1 + contarDigitos(numero / 10);
    }

    /*
        Suma de enteros consecutivos
        vamos a llamar a un met recursivo

        5 -> 5+4+3+2+1 = 15
    */
    private static void runEjemplo1() {
        int numero = 5;
        int resultado = sumaEnteros(numero);

        System.out.println("La suma de enteros del numero" + numero + "es " + resultado);

    }

    private static int sumaEnteros(int numero) {
        if(numero == 1)
            return 1;
        int resultado = numero + sumaEnteros(numero - 1);
        System.out.println(resultado);
        return resultado;
    }
}
