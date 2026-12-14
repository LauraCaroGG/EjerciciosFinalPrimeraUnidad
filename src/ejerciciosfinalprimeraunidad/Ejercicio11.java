/* Pide dos números al usuario: a y b. Deberá mostrarse true si ambos números son iguales
y false en caso contrario. */

package ejerciciosfinalprimeraunidad;

import java.util.Scanner;

public class Ejercicio11 {

    public static void main(String[] args) {
   
        Scanner sc = new Scanner(System.in);

        System.out.print("introduzca un número: ");
        double numero1 = sc.nextDouble();

        System.out.print("introduzca un número: ");
        double numero2 = sc.nextDouble();

        String respuesta = (numero1 == numero2) ? "True" : "False";
        System.out.println(respuesta);

        sc.close();
    }

}
