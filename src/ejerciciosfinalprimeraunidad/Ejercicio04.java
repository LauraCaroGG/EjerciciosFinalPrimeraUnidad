/* Crea un programa que pida la base y la altura de un triángulo y muestre su área */

package ejerciciosfinalprimeraunidad;

import java.util.Scanner;

public class Ejercicio04 {

    public static void main(String[] args) {
      
        Scanner sc = new Scanner(System.in);
        System.out.print("Inserte la altura del triángulo: ");
        double altura = sc.nextDouble();

        System.out.print("Inserte la base del triángulo: ");
        double base = sc.nextDouble();

        double area = (base * altura) / 2;
        System.out.println("el área del triángulo es: " + area);

        sc.close();
    }

}
