import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                System.out.println("Error: Se requiere el nombre del archivo y su tipo (JSON o TXT)");
                return;
            }

            String nombreArchivo = args[0];
            String tipoArchivo = args[1];

            if (tipoArchivo.equals("TXT")) { // Caso 1: archivo TXT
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

            } else if (tipoArchivo.equals("JSON")) { // Caso 2: archivo JSON
                String contenido = Files.readString(Path.of(nombreArchivo));
                String[] bloques = contenido.split("\\{");
                int contador = 0;

                for (int i = 1; i < bloques.length; i++) {
                    contador++;
                    String bloque = bloques[i];

                    String cedula = extraerValor(bloque, "cedula");
                    String posicion = extraerValor(bloque, "posicion");
                    String estado = extraerValor(bloque, "estado");

                    Jugador jugador = new Jugador(cedula, posicion, estado);

                    System.out.println(" " + contador + " - " +
                            jugador.getCedula() + ": " +
                            jugador.getPosicion() + ": " +
                            jugador.getEstado());
                }
            }

        } catch (Exception e) {
            System.out.println("Error al leer los datos del archivo");
        }
    }
    private static String extraerValor(String texto, String clave) {
        int inicio = texto.indexOf("\"" + clave + "\"");
        inicio = texto.indexOf(":", inicio) + 1;
        inicio = texto.indexOf("\"", inicio) + 1;
        int fin = texto.indexOf("\"", inicio);
        return texto.substring(inicio, fin);
    }
}

