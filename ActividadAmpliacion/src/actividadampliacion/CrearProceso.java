/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadampliacion;

import java.io.IOException;
import java.util.Arrays;


public class CrearProceso {
    public static void main(String[] args) throws IOException, InterruptedException {
        if(args.length <= 0){
            System.err.println("Necesito un comando a ejecutar");
            System.err.println(-1);
        }
        
        ProcessBuilder pb = new ProcessBuilder(args);
        try {
        Process proceso = pb.start();
        int valorSalida= proceso.waitFor();
            System.out.println("Ejecución de" + 
                    Arrays.toString(args) + "devuelve el valor de salida" 
                    + valorSalida);
        }catch(IOException ex){
            System.err.println("ioException");
            System.exit(-1);
        }catch(InterruptedException ex){
            System.err.println("El proceso hijo salio con error");
            System.exit(-1);
        }
    }
}

 
//Abre una terminal o consola en el directorio 
//donde está el archivo (por ejemplo src/actividadampliacion/CrearProceso.java).


//Ejecuta: javac src/actividadampliacion/CrearProceso.java
//Esto generará el archivo .class, normalmente en la misma 
//carpeta (si no tienes paquetes configurados en tu IDE).

//Ahora puedes ejecutar el programa pasándole un comando como argumento.
//Por ejemplo:
//En Windows: java actividadampliacion.CrearProceso notepad
//En linux: java actividadampliacion.CrearProceso gedit

//Recordar configurar en el run, para pasarle el comando directamente por ahí.
