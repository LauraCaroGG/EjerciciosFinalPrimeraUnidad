/* Solicita al usuario un número real y calcula su raíz cuadrada. Implementa el programa
utilizando el nombre cualificado de las clases, en lugar de utilizar ninguna importación. */

package ejerciciosfinalprimeraunidad;

import java.util.Scanner;

public class Ejercicio10 {

    public static void main(String[] args) {
        
        java.util.Scanner sc = new java.util.Scanner(System.in);

        java.lang.System.out.print("introduzca un número real: ");
        double numero = sc.nextDouble();

        double raiz = Math.sqrt(numero);

        java.lang.System.out.println("la raíz cuadrada del número es: " + raiz);

        sc.close();

    }

}

