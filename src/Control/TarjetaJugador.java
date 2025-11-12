package Control;

public class TarjetaJugador implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private String nombre;
    private EquipoEnum equipo;
    private String posicion;
    private String nacionalidad;
    private String imagenJugador;
    private int edad;
    private int numero;

    public TarjetaJugador(String nombre, EquipoEnum equipo, String posicion, String nacionalidad, String imagenJugador,
            int edad, int numero) {
        this.nombre = nombre;
        this.equipo = equipo;
        this.posicion = posicion;
        this.nacionalidad = nacionalidad;
        this.imagenJugador = imagenJugador;
        this.edad = edad;
        this.numero = numero;
    }

    public String getNombre() {
        return nombre;
    }

    public EquipoEnum getEquipo() {
        return equipo;
    }

    public String getPosicion() {
        return posicion;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public String getImagenJugador() {
        return imagenJugador;
    }

    public int getEdad() {
        return edad;
    }

    public int getNumero() {
        return numero;
    }

}
