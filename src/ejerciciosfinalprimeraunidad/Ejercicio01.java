/* Un economista te ha encargado un programa para realizar cálculos con el IVA. La aplicación
debe solicitar la base imponible y el IVA que se debe aplicar. Muestra en pantalla el importe
correspondiente al IVA y al total */

package ejerciciosfinalprimeraunidad;

import java.util.Scanner;

public class Ejercicio01 {

    public static void main(String[] args) {
      
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Inserte la base imponente: ");
        double base = sc.nextInt();
        
        System.out.print("Inserte el valor del iva (%): ");
        double iva = sc.nextInt();
 
        double impuesto = ((base * iva)/100);
        double total = base + impuesto;
        
        System.out.println("El valor correspondiente al IVA es: " + impuesto + "euros");
        System.out.println("El valor total es: " + total + "euros");
        
                
                
        sc.close();
        
       
    }
    
}
