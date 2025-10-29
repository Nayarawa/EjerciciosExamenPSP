package actividadampliacion;
import java.io.*;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class Ejercicio1 {
    public static void main(String[] args) throws InterruptedException {
            // Comprobamos que se ha insertado un comando 
        if (args.length == 0) {
            System.out.println("Error: Debes proporcionar un comando como argumento");
            return;
        }

        List<String> comando = Arrays.asList(args);
        System.out.println("Ejecutando comando: " + String.join(" ", comando));
        ProcessBuilder pb = new ProcessBuilder(comando);

        try {
            Process procesoHijo = pb.start();
            System.out.println("Iniciado proceso hijo");
            
            // Esperar máximo 2 segundos a que termine el procesoHijo hijo
            boolean tiempoEspera = procesoHijo.waitFor(2, TimeUnit.SECONDS);
            
            // Comprobamos si ha pasado más tiempo, si son más 2 dos segundos, terminamos el procesoHijo 
            if (!tiempoEspera) {
                System.out.println("Han pasado más de 2 segundos. Terminando...");
                procesoHijo.destroy(); 
                return;
            }
            
            // Obtener el valor de salida del procesoHijo
            int valorSalida = procesoHijo.exitValue();
            System.out.println("El valor de salida del proceso es: " + valorSalida);
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(procesoHijo.getInputStream()));
            StringBuilder salida = new StringBuilder();
            String linea;
            
            while ((linea = reader.readLine()) != null) {
                salida.append(linea).append("\n");
            }
            
            // Verificar error
            if (valorSalida != 0) {
                System.out.println("Error en la ejecución del proceso hijo:");
                System.out.println(salida.toString());
            } else {
                // Una vez que no hay errores, guardamos
                System.out.println("Salida del proceso hijo:");
                System.out.println(salida.toString());
                
                // Guardar en output.txt
                try (FileWriter writer = new FileWriter("output.txt")) {
                    writer.write(salida.toString());
                    System.out.println("La salida se ha guardado en output.txt");
                } catch (IOException e) {
                    System.out.println("Error al guardar en output.txt: " + e.getMessage());
                }
            }
            
        } catch (IOException e) {
            System.out.println("Error al ejecutar el proceso hijo: " + e.getMessage());
        }
    }
}