/* Diseña una aplicación que solicite al usuario que introduzca una cantidad de segundos. La
aplicación debe mostrar cuántas horas, minutos y segundos hay en el número de segundos
introducidos por el usuario. */

package ejerciciosfinalprimeraunidad;

import java.util.Scanner;

public class Ejercicio06 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("introduce un valor de segundos: ");
                double segundos = sc.nextDouble() ;
                
                double horas = segundos / 3600 ;
                double minutos = segundos / 60 ;
               
        System.out.println("El equivalente en horas es: " + horas + " horas");
        System.out.println("El equivalente en minutos es: " + minutos + " minutos");
        
        sc.close();
    }
    
}
