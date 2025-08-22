import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        funciones fun = new funciones();
        boolean menu = false;

        while (!menu) {
            System.out.println("Elige una opcion del 1-3 para ejecutar o presione 0 para salir: ");
            int opc = sc.nextInt();
            sc.nextLine();

            switch (opc) {
                case 1:
                    System.out.println("Ingrese un numero: ");
                    Integer a = sc.nextInt();
                    Integer suma = fun.digitsSum(a);
                    System.out.println("La suma de todos los digitos del numero " + a + " es: " + suma);

                    break;
                case 2:
                    System.out.println("Ingrese la palabra a evaluar: ");
                    String palabra = sc.nextLine();
                    Boolean resultado = fun.isPalindrome(palabra);
                    if (resultado == true) {
                        System.out.println("la palabra " + palabra + " si es palindromo.");
                    }else{
                        System.out.println("la palabra " + palabra + " no es palindromo.");
                    }

                    break;
                case 3:
                    Integer[] lista = {5, -2, 10, 0, 3, -7};
                    Integer[] listaOrdenada = fun.integerSort(lista);

                    for (int i = 0; i < listaOrdenada.length; i++) {
                        System.out.print(listaOrdenada[i] + " ");
                    }

                    break;
                case 0:
                    menu = true;
                    break;
                default:
                    System.out.println("Ingrese una opcion valida!");

            }

        }
    }
}
