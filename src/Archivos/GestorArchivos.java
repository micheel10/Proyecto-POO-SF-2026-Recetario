package Archivos;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import Control.Usuario;
import Control.Equipos;
import java.util.ArrayList;

public class GestorArchivos implements GestorDatos {

    private static final String RUTA_DATOS = "data" + File.separator;

    public void guardarUsuario(HashMap<String, Usuario> usuarios) {
        try {
            guardarDatoSerializado(RUTA_DATOS + "usuarios.ser", usuarios);
            System.out.println("Usuarios guardados exitosamente en " + RUTA_DATOS + "usuarios.ser");
        } catch (IOException e) {
            System.err.println("Error al guardar los usuarios: " + e.getMessage());
        }
    }

    public HashMap<String, Usuario> cargarUsuario() {
        try {
            HashMap<String, Usuario> usuarios = cargarDatoSerializado(RUTA_DATOS + "usuarios.ser");
            System.out.println("Usuarios cargados exitosamente desde " + RUTA_DATOS + "usuarios.ser");
            return usuarios;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar los usuarios: " + e.getMessage());
            return null;
        }
    }

    public void guardarEquipos(ArrayList<Equipos> equipos) {
        try {
            guardarDatoSerializado(RUTA_DATOS + "equipos.ser", equipos);
            System.out.println("Equipos guardados exitosamente en " + RUTA_DATOS + "equipos.ser");
        } catch (IOException e) {
            System.err.println("Error al guardar los equipos: " + e.getMessage());
        }
    }

    public ArrayList<Equipos> cargarEquipos() {
        try {
            ArrayList<Equipos> equipos = cargarDatoSerializado(RUTA_DATOS + "equipos.ser");
            System.out.println("Equipos cargados exitosamente desde " + RUTA_DATOS + "equipos.ser");
            return equipos;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar los equipos: " + e.getMessage());
            return null;
        }
    }

}
