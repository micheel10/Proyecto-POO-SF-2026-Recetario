package Archivos;

import java.io.File;
import java.io.IOException;

public interface GestorDatos {

    default void verificarYCrearArchivo(String rutaArchivo) throws IOException {
        File archivo = new File(rutaArchivo);
        File carpeta = archivo.getParentFile();
        if (carpeta != null && !carpeta.exists()) {
            carpeta.mkdirs();
        }
        if (!archivo.exists()) {
            archivo.createNewFile();
        }
    }

    default <T extends java.io.Serializable> void guardarDatoSerializado(String rutaArchivo, T objeto)
            throws IOException {
        verificarYCrearArchivo(rutaArchivo);
        try (java.io.ObjectOutputStream oos = new java.io.ObjectOutputStream(
                new java.io.FileOutputStream(rutaArchivo))) {
            oos.writeObject(objeto);
        }
    }

    default <T extends java.io.Serializable> T cargarDatoSerializado(String rutaArchivo)
            throws IOException, ClassNotFoundException {
        try (java.io.ObjectInputStream ois = new java.io.ObjectInputStream(new java.io.FileInputStream(rutaArchivo))) {
            return (T) ois.readObject();
        }
    }
}
