
package actividadampliacion;

import java.io.IOException;
import java.util.Scanner;

public class Leerweb {
   
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce hasta 3 páginas web separadas por @");
        
        //Usuario introduce webs con el @
        String websIntroducidas = scanner.nextLine();


        // Comprobamos que hay texto en la cadena introducida por el usuario ni que haya espacios en blanco
        if (websIntroducidas != null && !websIntroducidas.trim().isEmpty()) {
            try {
                ProcessBuilder pb = new ProcessBuilder("java", "Visitaweb.java", websIntroducidas);
                //Iniciamos el proceso
                pb.start();

            } catch (IOException e) {
                System.err.println("Error" + e.getMessage());
            }
        } else {
            System.out.println("Tienes que introducir una web con @ en vez de espacios");
        }
        
        scanner.close();

    }

}
