package Control;

import java.util.ArrayList;
import Archivos.GestorArchivos;

public class ControladorEquipos {

    public void modificarTarjetaDeEquipo(Equipos equipo, TarjetaJugador tarjetaAntigua, TarjetaJugador tarjetaNueva) {
        if (equipo != null && tarjetaAntigua != null && tarjetaNueva != null) {
            equipo.eliminarTarjeta(tarjetaAntigua);
            equipo.agregarTarjeta(tarjetaNueva);
            gestorArchivos.guardarEquipos(listaEquipos);
        }
    }

    private ArrayList<Equipos> listaEquipos;
    private ControladorPrincipal controladorPrincipal;
    private GestorArchivos gestorArchivos = new GestorArchivos();

    public ControladorEquipos(ControladorPrincipal controladorPrincipal) {
        this.controladorPrincipal = controladorPrincipal;
        listaEquipos = cargarequiposExistentes();
        inicializarEquiposPredefinidos();
    }

    private ArrayList<Equipos> cargarequiposExistentes() {
        ArrayList<Equipos> equiposCargados = gestorArchivos.cargarEquipos();
        if (equiposCargados != null) {
            return equiposCargados;
        } else {
            return new ArrayList<>();
        }
    }

    public void inicializarEquiposPredefinidos() {
        if (listaEquipos.isEmpty()) {
            for (EquipoEnum equipoEnum : EquipoEnum.values()) {
                crearEquipo(equipoEnum.name(), equipoEnum);
            }
            gestorArchivos.guardarEquipos(listaEquipos);
        }
    }

    public void crearEquipo(String nombreEquipo, EquipoEnum equipo) {
        Equipos nuevoEquipo = new Equipos(nombreEquipo, equipo);
        boolean agregado = listaEquipos.add(nuevoEquipo);
        if (agregado) {
            gestorArchivos.guardarEquipos(listaEquipos);
        }
    }

    public void eliminarEquipo(Equipos equipo) {
        boolean eliminado = listaEquipos.remove(equipo);
        if (eliminado) {
            gestorArchivos.guardarEquipos(listaEquipos);
        }
    }

    public Equipos buscarEquipoPorEnum(EquipoEnum equipoEnum) {
        for (Equipos equipo : listaEquipos) {
            if (equipo.getEquipo() == equipoEnum) {
                return equipo;
            }
        }
        return null;
    }

    public void agregarTarjetaAEquipo(Equipos equipo, TarjetaJugador tarjeta) {
        if (equipo != null && tarjeta.getEquipo() == equipo.getEquipo()) {
            int antes = equipo.getCantidadTarjetas();
            equipo.agregarTarjeta(tarjeta);
            if (equipo.getCantidadTarjetas() != antes) {
                gestorArchivos.guardarEquipos(listaEquipos);
            }
        }
    }

    public void eliminarTarjetaDeEquipo(Equipos equipo, TarjetaJugador tarjeta) {
        if (equipo != null) {
            boolean eliminado = equipo.eliminarTarjeta(tarjeta);
            if (eliminado) {
                gestorArchivos.guardarEquipos(listaEquipos);
            }
        }
    }

    public TarjetaJugador obtenerTarjetaDeEquipo(Equipos equipo, int indice) {
        if (equipo != null) {
            return equipo.obtenerTarjeta(indice);
        }
        return null;
    }

    public TarjetaJugador buscarJugadorPorNumero(Equipos equipo, int numero) {
        if (equipo == null)
            return null;
        return equipo.buscarJugadorPorNumero(numero);
    }

    public void agregarCuerpoTecnicoAEquipo(Equipos equipo, String nombreMiembro) {
        if (equipo != null && nombreMiembro != null) {
            int antes = equipo.getCantidadCuerpoTecnico();
            equipo.agregarCuerpoTecnico(nombreMiembro);
            if (equipo.getCantidadCuerpoTecnico() != antes) {
                gestorArchivos.guardarEquipos(listaEquipos);
            }
        }
    }

    public void eliminarCuerpoTecnicoDeEquipo(Equipos equipo, String nombreMiembro) {
        if (equipo != null && nombreMiembro != null) {
            boolean eliminado = equipo.eliminarCuerpoTecnico(nombreMiembro);
            if (eliminado) {
                gestorArchivos.guardarEquipos(listaEquipos);
            }
        }
    }

    public String buscarCuerpoTecnicoPorNombre(Equipos equipo, String nombre) {
        if (equipo == null)
            return null;
        return equipo.buscarCuerpoTecnicoPorNombre(nombre);
    }

    public ArrayList<String> obtenerCuerpoTecnico(Equipos equipo) {
        if (equipo == null)
            return new ArrayList<>();
        return equipo.getCuerpoTecnico();
    }

    public ArrayList<Equipos> getListaEquipos() {
        return new ArrayList<>(listaEquipos);
    }

    public boolean equipoEstaLleno(Equipos equipo) {
        return equipo != null && equipo.estaLleno();
    }

}
