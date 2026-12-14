/* Modifica la Actividad 2 para que, indicando dos números n y m, diga qué cantidad hay que
sumarle a n para que sea múltiplo de m */

package ejerciciosfinalprimeraunidad;

import java.util.Scanner;

public class Ejercicio03 {

    public static void main(String[] args) {
      
        Scanner sc = new Scanner(System.in);
        System.out.print("Inserte un número entero: ");
        int entero1 = sc.nextInt();

        System.out.print("Inserte otro número entero: ");
        int entero2 = sc.nextInt();

        int cantidad = (entero1 - (entero2 % entero1)) % entero1;
        System.out.println(cantidad);

        sc.close();
    }

}
