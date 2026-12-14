/* Solicita al usuario tres distancias:
▪ La primera, medida en milímetros.
▪ La segunda, medida en centímetros.
▪ La última, medida en metros.
Diseña un programa que muestre la suma de las tres longitudes introducidas (medida en
centímetros). */

package ejerciciosfinalprimeraunidad;

import java.util.Scanner;

public class Ejercicio07 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("introduce un valor en milímetros: ");
        double milimetros = sc.nextDouble();

        System.out.print("introduce un valor de centímetros: ");
        double centimetros = sc.nextDouble();

        System.out.print("introduce un valor en metros: ");
        double metros = sc.nextDouble();

        double milimetrosSuma = milimetros / 10;
        double metrosSuma = metros * 10;

        double suma = milimetrosSuma + centimetros + metrosSuma;

        System.out.println("la suma en centímetros es igual a: " + suma + "centímetros");

        sc.close();
    }

}
