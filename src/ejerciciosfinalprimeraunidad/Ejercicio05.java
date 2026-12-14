/* Dado el siguiente polinomio de segundo grado:
𝑦 = 𝑎𝑥2 + 𝑏𝑥 + 𝑐
crea un programa que pida los coeficientes a, b y c, así como el valor de x, y calcule el valor
correspondiente de y. */

package ejerciciosfinalprimeraunidad;

import java.util.Scanner;

public class Ejercicio05 {

    public static void main(String[] args) {
      
        Scanner sc = new Scanner(System.in);

        System.out.println("introduce el valor de a: ");
        double a = sc.nextDouble();

        System.out.println("introduce el valor de b: ");
        double b = sc.nextDouble();

        System.out.println("introduce el valor de c: ");
        double c = sc.nextDouble();

        System.out.println("introduce el valor de x: ");
        double x = sc.nextDouble();

        double y = (a * (x * x)) + (b * x) + c;

        System.out.println("el valor de y es: " + y);

        sc.close();

    }

}
