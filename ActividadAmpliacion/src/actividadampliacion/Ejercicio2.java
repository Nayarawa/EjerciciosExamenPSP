package actividadampliacion;

import java.io.*;
import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {

        Process procesoReverse = null;
        BufferedWriter bw = null;
        BufferedReader br = null;
        FileWriter fileWriter = null;
        Scanner scanner = new Scanner(System.in);
        String entradaUsuario;

        try {

            // Ejecutamos el Reverse
            ProcessBuilder pb = new ProcessBuilder("java", "-jar", "Reverse.jar");
            procesoReverse = pb.start();
            bw = new BufferedWriter(new OutputStreamWriter(procesoReverse.getOutputStream()));
            br = new BufferedReader(new InputStreamReader(procesoReverse.getInputStream()));

            // creamos el archivo Reverses.txt
            fileWriter = new FileWriter("reverses.txt");

            System.out.println("A partir de ahora todas las cadenas que me introduzcas y pulses enter yo les daré la vuelta, cuando termines, escribe la cadena: stop");

            while (true) {
                // El usuario intruduce una cadena
                entradaUsuario = scanner.nextLine();

                // Escribimos la cadena del usuarui
                bw.write(entradaUsuario);
                bw.newLine();
                bw.flush();

                // Comprobamos si el usuario ha introducido un stop
                if (entradaUsuario.equals("stop")) {
                    break;
                }

                String respuesta = br.readLine();

                if (respuesta != null) {
                    //Devolvemos cadena del reves
                    System.out.println("La cadena dada la vuelta es: " + respuesta);

                    //Escribimos la cadena en el reverses.txt
                    fileWriter.write(respuesta);
                    fileWriter.write(System.lineSeparator());
                }
            }

            System.out.println("Encantado de haber jugado contigo, un saludo.");

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            //Cerramos todos los buffered, file y procesos
            try {
                if (bw != null || br != null || fileWriter != null || procesoReverse != null) {
                    bw.close();
                    br.close();
                    fileWriter.close();
                    procesoReverse.destroy();
                }
                }catch (IOException e) {
                System.err.println("Error al cerrar recursos: " + e.getMessage());
            }
                scanner.close();
            }
        }
    }
