package actividadampliacion;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Visitaweb {

    public static void main(String[] args) {
        //Comprobamos que se introducen webs
        if (args.length == 0) {
            System.out.println("ERROR: No se han recibido webs para visitar");
            return;
        }

        //Obtenemos cadena con las webs
        String websRecibidas = args[0];

        //Usamos el método split para dividir la cadena en un array de strings pasandole el @ como separador
        String[] listaWebs = websRecibidas.split("@");

        //Comprobamos que no hay más de 3 url
        if (listaWebs.length > 3) {
            System.out.println("El máximo de webs es 3");
            return;
        }

        // Usamos una lista para construir el comando dinámicamente.
        List<String> comando = new ArrayList<>();
        comando.add("firefox"); // El primer elemento es el programa a ejecutar.

        // Recorremos el array y le ponemos el protocolo https
        for (String web : listaWebs) {
            comando.add("https://" + web);
        }

        try {
            ProcessBuilder pb = new ProcessBuilder(comando);
            //Ejecutamos el proceso que abrirás pestañas en el firefox
            pb.start();
        } catch (IOException e) {
            System.err.println("Error al ejecutar el comando");
        }
    }
}
