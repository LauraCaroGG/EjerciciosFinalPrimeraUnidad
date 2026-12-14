/* Una empresa que gestiona un parque acuático te solicita una aplicación que les ayude a
calcular el importe que hay que cobrar en la taquilla por la compra de una serie de entradas
(cuyo número será introducido por el usuario).
Existen dos tipos de entrada: infantiles, que cuestan 15,50 €, y de adultos, que cuestan 20 €.
En el caso de que el importe total sea igual o superior a 100 €, se aplicará automáticamente
un bono descuento del 5 % */
package ejerciciosfinalprimeraunidad;

import java.util.Scanner;

public class Ejercicio09 {

    public static void main(String[] args) {
        
Scanner sc = new Scanner(System.in);
        
        System.out.print("introduzca número de tickets adultos: ");
        int adultos = sc.nextInt();
        
         System.out.print("introduzca número de tickets infantiles: ");
         int infantiles = sc.nextInt();
         
         double entradas = (adultos * 20) + (infantiles * 15.50);
         
         System.out.println("importe total a pagar: " + entradas + " euros");
         
         double descuento = (entradas - (entradas * 5)/100); 
         
         if (entradas >= 100) {System.out.print("bono aplicado del 5% : " + descuento);
         
    } else {
         System.out.println("no posee bono de descuento");
        }
         sc.close();
    }
    
}

