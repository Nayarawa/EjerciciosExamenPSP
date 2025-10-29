/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadampliacion;

import java.util.Scanner;

/**
 *
 * @author araya
 */
public class ConversionTiempo {
public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        
        int dias;
        int diastotal;
        int horas;
        int horastotal;
        int minutos;
        int segundos;
        
       System.out.println("Introduce los segundos que han pasado");
       int pasados = teclat.nextShort();
       
        dias = pasados / 86400;
        diastotal= dias % 86400;
        horas = diastotal / 3600;        
        horastotal= horas % 3600;        
        minutos = horastotal / 60;
        segundos = minutos % 60;
        
        
       System.out.printf("Dias: (%.0f)", diastotal);
       System.out.printf("Horas: (%.0f)", horastotal);
       System.out.printf("Minutos: (%.0f)", minutos);
       System.out.printf("Segundos: (%.0f)", segundos);
        
}
}