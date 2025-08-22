import java.util.ArrayList;
import java.util.List;

public class funciones {

    public Integer digitsSum(Integer num) {

        String numero = num.toString();
        Integer suma = 0;

        for (int i = 0; i < numero.length(); i++) {
            suma += Integer.parseInt(String.valueOf(numero.charAt(i)));
        }

        return suma;
    }

    public Boolean isPalindrome(String palabra) {

        palabra = palabra.toLowerCase().trim().replace(" ", "");
        int tamañoPalabra = palabra.length();

        for (int i = 0; i < tamañoPalabra; i++) {

            if (palabra.charAt(i) != palabra.charAt(tamañoPalabra - 1)) {
                return false;
            }
            tamañoPalabra -= 1;
        }

        return true;
    }

    public Integer [] integerSort(Integer[] list) {
        for (int i = 0; i < list.length; i++) {
            Integer aux = list[i];
            for (int j = i + 1; j < list.length; j++) {

                if (list[i] > list[j]) {
                    list[i] = list[j];
                    list[j] = aux;
                    aux = list[i];
                }

            }
        }

        return list;
    }


}
