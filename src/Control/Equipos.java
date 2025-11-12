package Control;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Equipos implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private String nombreEquipo;
    private ArrayList<String> cuerpoTecnico;
    private EquipoEnum equipo;
    private Map<String, TarjetaJugador> tarjetas; // clave: nombre normalizado
    private static final int LIMITE_TARJETAS = 18;
    private static final int LIMITE_CUERPO_TECNICO = 5;

    public Equipos(String nombreEquipo, EquipoEnum equipo) {
        this.nombreEquipo = nombreEquipo;
        this.tarjetas = new HashMap<>();
        this.equipo = equipo;
        this.cuerpoTecnico = new ArrayList<>();
    }

    public void agregarTarjeta(TarjetaJugador tarjeta) {
        if (tarjeta == null)
            return;
        if (estaLleno())
            return;
        if (tarjeta.getEquipo() == this.equipo) {
            String key = normalizarNombre(tarjeta.getNombre());
            tarjetas.putIfAbsent(key, tarjeta);
        }
    }

    public void agregarCuerpoTecnico(String nombre) {
        if (nombre == null)
            return;
        String limpio = nombre.trim();
        if (limpio.isEmpty())
            return;
        if (cuerpoTecnicoEstaLleno())
            return;
        if (!existeMiembroCuerpoTecnico(limpio)) {
            cuerpoTecnico.add(limpio);
        }
    }

    public boolean eliminarTarjeta(TarjetaJugador tarjeta) {
        if (tarjeta == null)
            return false;
        String key = normalizarNombre(tarjeta.getNombre());
        return tarjetas.remove(key) != null;
    }

    public boolean eliminarCuerpoTecnico(String nombre) {
        if (nombre == null)
            return false;
        return cuerpoTecnico.remove(nombre.trim());
    }

    public TarjetaJugador obtenerTarjeta(int indice) {
        ArrayList<TarjetaJugador> lista = new ArrayList<>(tarjetas.values());
        if (indice >= 0 && indice < lista.size()) {
            return lista.get(indice);
        }
        return null;
    }

    public String obtenerCuerpoTecnico(int indice) {
        if (indice >= 0 && indice < cuerpoTecnico.size())
            return cuerpoTecnico.get(indice);
        return null;
    }

    public TarjetaJugador buscarJugadorPorNumero(int numero) {
        for (TarjetaJugador t : tarjetas.values())
            if (t.getNumero() == numero)
                return t;
        return null;
    }

    public TarjetaJugador buscarJugadorPorNombre(String nombre) {
        if (nombre == null)
            return null;
        return tarjetas.get(normalizarNombre(nombre));
    }

    public String buscarCuerpoTecnicoPorNombre(String nombre) {
        if (nombre == null)
            return null;
        String n = nombre.trim().toLowerCase();
        for (String t : cuerpoTecnico)
            if (t.trim().toLowerCase().equals(n))
                return t;
        return null;
    }

    private boolean existeMiembroCuerpoTecnico(String nombre) {
        return buscarCuerpoTecnicoPorNombre(nombre) != null;
    }

    public int getCantidadTarjetas() {
        return tarjetas.size();
    }

    public int getCantidadCuerpoTecnico() {
        return cuerpoTecnico.size();
    }

    public boolean estaLleno() {
        return tarjetas.size() >= LIMITE_TARJETAS;
    }

    public boolean cuerpoTecnicoEstaLleno() {
        return cuerpoTecnico.size() >= LIMITE_CUERPO_TECNICO;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public ArrayList<TarjetaJugador> getTarjetas() {
        return new ArrayList<>(tarjetas.values());
    }

    public ArrayList<String> getCuerpoTecnico() {
        return new ArrayList<>(cuerpoTecnico);
    }

    public static int getLimiteTarjetas() {
        return LIMITE_TARJETAS;
    }

    public static int getLimiteCuerpoTecnico() {
        return LIMITE_CUERPO_TECNICO;
    }

    public EquipoEnum getEquipo() {
        return equipo;
    }

    public void setEquipo(EquipoEnum equipo) {
        this.equipo = equipo;
    }

    private String normalizarNombre(String nombre) {
        return nombre == null ? null : nombre.trim().toLowerCase();
    }
}
