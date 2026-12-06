package Control;

import Archivos.GeneradorPDF;
import Archivos.GestorArchivos;
import Archivos.GestorImagenes;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import javax.imageio.ImageIO;

public class ControladorRecetas {
    private GestorArchivos gestorArchivos;
    private ArrayList<Receta> listaRecetas;

    public ControladorRecetas(GestorArchivos gestorArchivos) {
        this.gestorArchivos = gestorArchivos;
        listaRecetas = cargarRecetasExistentes();
        inicializarRecetasPredefinidas();
    }

    private ArrayList<Receta> cargarRecetasExistentes() {
        ArrayList<Receta> recetasCargadas = gestorArchivos.cargarRecetas();
        if (recetasCargadas != null) {
            return recetasCargadas;
        } else {
            return new ArrayList<>();
        }
    }

    public void inicializarRecetasPredefinidas() {
        if (listaRecetas.isEmpty()) {
            try {
                listaRecetas = gestorArchivos.cargarRecetasIniciales();
                gestorArchivos.guardarRecetas(listaRecetas);
            } catch (IOException e) {
                System.err.println("No se pudieron cargar las recetas iniciales: " + e.getMessage());
            }
        }
    }

    // ------------------------------------------------------------------
    //  CONSULTAR
    // ------------------------------------------------------------------

    public ArrayList<Receta> getListaRecetas() {
        return new ArrayList<>(listaRecetas);
    }

    public ArrayList<Receta> listarOrdenadas() {
        ArrayList<Receta> copia = getListaRecetas();
        Collections.sort(copia, new Comparator<Receta>() {
            @Override
            public int compare(Receta r1, Receta r2) {
                int compCategoria = r1.getCategoria().compareTo(r2.getCategoria());
                if (compCategoria != 0) {
                    return compCategoria;
                }
                return r1.getNombre().compareToIgnoreCase(r2.getNombre());
            }
        });
        return copia;
    }

    public ArrayList<Receta> filtrar(CategoriaEnum categoria, String texto) {
        String buscado = (texto == null) ? "" : texto.trim().toLowerCase();
        ArrayList<Receta> resultado = new ArrayList<>();
        for (Receta r : listarOrdenadas()) {
            boolean coincideCategoria = (categoria == null || r.getCategoria() == categoria);
            boolean coincideTexto = buscado.isEmpty()
                    || r.getNombre().toLowerCase().contains(buscado)
                    || r.getClave().toLowerCase().contains(buscado);
            if (coincideCategoria && coincideTexto) {
                resultado.add(r);
            }
        }
        return resultado;
    }

    public Receta buscarPorClave(String clave) {
        if (clave == null) {
            return null;
        }
        for (Receta r : listaRecetas) {
            if (r.getClave().equalsIgnoreCase(clave.trim())) {
                return r;
            }
        }
        return null;
    }

    public int getCantidadRecetas() {
        return listaRecetas.size();
    }

    // ------------------------------------------------------------------
    //  AGREGAR
    // ------------------------------------------------------------------

    public void agregarReceta(String clave, String nombre, CategoriaEnum categoria, String ingredientes,
            String preparacion, String tiempo, String porciones, File imagen) throws ValidacionException {
        Receta nueva = validar(clave, nombre, categoria, ingredientes, preparacion, tiempo, porciones, imagen, null);
        if (imagen == null) {
            throw new ValidacionException("Debes seleccionar la imagen del producto terminado.");
        }

        String nombreImagen;
        try {
            nombreImagen = GestorImagenes.guardar(imagen, nueva.getClave());
        } catch (IOException e) {
            throw new ValidacionException("No se pudo guardar la imagen: " + e.getMessage());
        }
        nueva.setImagen(nombreImagen);

        listaRecetas.add(nueva);
        try {
            gestorArchivos.guardarRecetas(listaRecetas);
            generarPdf(nueva);
        } catch (IOException e) {
            listaRecetas.remove(nueva);
            GestorImagenes.eliminar(nombreImagen);
            throw new ValidacionException("No se pudo guardar la receta: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------------
    //  MODIFICAR
    // ------------------------------------------------------------------

    public void modificarReceta(String claveOriginal, String clave, String nombre, CategoriaEnum categoria,
            String ingredientes, String preparacion, String tiempo, String porciones, File imagen)
            throws ValidacionException {
        Receta existente = buscarPorClave(claveOriginal);
        if (existente == null) {
            throw new ValidacionException("No existe una receta con la clave " + claveOriginal + ".");
        }
        Receta cambios = validar(clave, nombre, categoria, ingredientes, preparacion, tiempo, porciones, imagen,
                existente.getClave());

        String imagenAnterior = existente.getImagen();
        String imagenFinal = imagenAnterior;
        if (imagen != null) {
            try {
                imagenFinal = GestorImagenes.guardar(imagen, cambios.getClave());
            } catch (IOException e) {
                throw new ValidacionException("No se pudo guardar la imagen: " + e.getMessage());
            }
        }
        cambios.setImagen(imagenFinal);

        int posicion = listaRecetas.indexOf(existente);
        listaRecetas.set(posicion, cambios);
        try {
            gestorArchivos.guardarRecetas(listaRecetas);
        } catch (IOException e) {
            listaRecetas.set(posicion, existente);
            if (imagen != null) {
                GestorImagenes.eliminar(imagenFinal);
            }
            throw new ValidacionException("No se pudo guardar la receta: " + e.getMessage());
        }

        if (imagen != null) {
            GestorImagenes.eliminar(imagenAnterior);
        }
        if (!existente.getClave().equals(cambios.getClave())) {
            new File(GestorArchivos.CARPETA_PDF, existente.getClave() + ".pdf").delete();
        }
        try {
            generarPdf(cambios);
        } catch (IOException e) {
            System.err.println("No se pudo regenerar el PDF: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------------
    //  ELIMINAR
    // ------------------------------------------------------------------

    public void eliminarReceta(String clave) throws ValidacionException {
        Receta existente = buscarPorClave(clave);
        if (existente == null) {
            throw new ValidacionException("No existe una receta con la clave " + clave + ".");
        }
        int posicion = listaRecetas.indexOf(existente);
        listaRecetas.remove(existente);
        try {
            gestorArchivos.guardarRecetas(listaRecetas);
        } catch (IOException e) {
            listaRecetas.add(posicion, existente);
            throw new ValidacionException("No se pudo eliminar la receta: " + e.getMessage());
        }
        GestorImagenes.eliminar(existente.getImagen());
        new File(GestorArchivos.CARPETA_PDF, existente.getClave() + ".pdf").delete();
    }

    // ------------------------------------------------------------------
    //  IMÁGENES Y PDF
    // ------------------------------------------------------------------

    public BufferedImage cargarImagen(Receta receta) {
        return GestorImagenes.cargar(receta);
    }

    public BufferedImage leerImagenPrevia(File archivo) throws IOException {
        return ImageIO.read(archivo);
    }

    public File generarPdf(Receta receta) throws IOException {
        GestorArchivos.crearCarpetas();
        File destino = new File(GestorArchivos.CARPETA_PDF, receta.getClave() + ".pdf");
        GeneradorPDF.generar(receta, cargarImagen(receta), destino);
        return destino;
    }

    public void exportarPdf(Receta receta, File destino) throws IOException {
        File original = generarPdf(receta);
        Files.copy(original.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }

    // ------------------------------------------------------------------
    //  VALIDACIÓN
    // ------------------------------------------------------------------

    private Receta validar(String clave, String nombre, CategoriaEnum categoria, String ingredientes,
            String preparacion, String tiempo, String porciones, File imagen, String claveOriginal)
            throws ValidacionException {
        String claveLimpia = Validador.clave(clave);
        Receta conEsaClave = buscarPorClave(claveLimpia);
        if (conEsaClave != null && !conEsaClave.getClave().equalsIgnoreCase(claveOriginal)) {
            throw new ValidacionException("Ya existe una receta con la clave " + claveLimpia + ".");
        }

        String nombreLimpio = Validador.soloLetras(nombre, "Nombre de la receta");
        for (Receta r : listaRecetas) {
            boolean mismoNombre = r.getNombre().equalsIgnoreCase(nombreLimpio);
            boolean esLaMisma = r.getClave().equalsIgnoreCase(claveOriginal);
            if (mismoNombre && !esLaMisma) {
                throw new ValidacionException("La receta \"" + nombreLimpio + "\" ya está registrada.");
            }
        }

        if (categoria == null) {
            throw new ValidacionException("Selecciona una categoría.");
        }
        String ingredientesLimpios = Validador.textoObligatorio(ingredientes, "Ingredientes", 3000);
        String preparacionLimpia = Validador.textoObligatorio(preparacion, "Modo de preparación", 5000);
        int minutos = Validador.entero(tiempo, "Tiempo de cocción (minutos)", 1, 1440);
        int numPorciones = Validador.entero(porciones, "Porciones", 1, 100);

        if (imagen != null) {
            Validador.imagen(imagen);
        }
        return new Receta(claveLimpia, nombreLimpio, categoria, ingredientesLimpios, preparacionLimpia,
                minutos, numPorciones, "");
    }
}