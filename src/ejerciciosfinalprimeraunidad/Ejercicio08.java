/* Un biólogo está realizando un estudio de distintas especies de invertebrados y necesita
una aplicación que le ayude a contabilizar el número de patas que tienen en total todos los
animales capturados durante una jornada de trabajo.
Para ello, ha solicitado que escribas una aplicación a la que hay que proporcionar:
▪ El número de hormigas capturadas (6 patas).
▪ El número de arañas capturadas (8 patas).
▪ El número de cochinillas capturadas (14 patas).
La aplicación debe mostrar el número total de patas. */

package ejerciciosfinalprimeraunidad;

import java.util.Scanner;

public class Ejercicio08 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("introduce el número de hormigas: ");
        int hormigas = sc.nextInt();

        System.out.print("introduce el número de arañas: ");
        int aranas = sc.nextInt();

        System.out.print("introduce el número de cochinillas: ");
        int cochinillas = sc.nextInt();

        int patas = (hormigas * 6) + (aranas * 8) + (cochinillas * 14);

        System.out.println("suma un total de " + patas + " patas");

        sc.close();
    }

}

