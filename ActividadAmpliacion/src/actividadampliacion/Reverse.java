package actividadampliacion;

import java.util.Scanner;


public class Reverse {

    public static void main(String[] args) {

        // Leemos la entrada
        Scanner scanner = new Scanner(System.in);
        String linea;

        while (scanner.hasNextLine()) {
            linea = scanner.nextLine();

            // Comprobamos si es stop
            if (linea.equals("stop")) {
                break;
            }

            // Inviertimos la cadena
            String invertida = new StringBuilder(linea).reverse().toString();

            // Escribe la cadena invertida en la salida estándar
            System.out.println(invertida);
        }

        scanner.close();
    }
}