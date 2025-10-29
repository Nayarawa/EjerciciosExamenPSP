/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividadampliacion;

import java.util.Scanner;


public class ActividadAmpliacion {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        
        
        System.out.println("Datos del punto A");
        System.out.print("X1 = ");
        double X1 = teclat.nextDouble();
        System.out.print("Y1 = ");
        double Y1 = teclat.nextDouble();
                
        System.out.println("Datos del punto B");
        System.out.print("X2 = ");
        double X2 = teclat.nextDouble();
        System.out.print("Y2 = ");
        double Y2 = teclat.nextDouble();
        
        double X;
        double Y;
        double sumaXY;
        double restaX;
        double restaY;
                
        X= X2 - X1;
        Y= Y2 - Y1;
                
       X =Math.pow(X, 2);
       Y =Math.pow(Y, 2);
      
      sumaXY = X + Y;
      
      
      double sumatotal = Math.sqrt(sumaXY);
      
       
       System.out.printf("La distancia entre (%.0f , %.0f) y (%.0f, %.0f) es %.2f", X1, Y1, X2, Y2, sumatotal);
    }
    
}
