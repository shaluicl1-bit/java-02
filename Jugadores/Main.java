import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            String nombreArchivo = "datos.txt";

            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));

            int contador = 0;

            for (String linea : datos) {
                contador++;

                String[] campos = linea.split(";");

                String cedula = campos[0];
                String posicion = campos[1];
                String estado = campos[2];

                Jugador jugador = new Jugador(cedula, posicion, estado);

                System.out.println(" " + contador + " - " +
                                   jugador.getCedula() + ": " +
                                   jugador.getPosicion() + ": " +
                                   jugador.getEstado());
            }
        } catch (Exception e) {
            System.out.println("Error al leer los datos del archivo");
        }
    }
}




