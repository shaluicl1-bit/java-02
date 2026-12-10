public class Jugador {

    // Definición de atributos
    private String cedula;
    private String posicion;
    private String estado;

    // Método constructor
    public Jugador(String cedula, String posicion, String estado) {
        this.cedula = cedula;
        this.posicion = posicion;
        this.estado = estado;
    }

    // Métodos para acceder a los atributos
    public String getCedula() {
        return this.cedula;
    }

    public String getPosicion() {
        return this.posicion;
    }

    public String getEstado() {
        return this.estado;
    }
}

