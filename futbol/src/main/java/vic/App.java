package vic;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

public class App {
    public static void main(String[] args) {
        try {
            String contenido = new String(Files.readAllBytes(Paths.get("../json/jugadores.json")));
            System.out.println(contenido);
        } catch (IOException e) {
            System.out.println("No se pudo encontrar el archivo: " + e.getMessage());
        }
    }
}


