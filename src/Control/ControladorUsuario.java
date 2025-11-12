package Control;

import Archivos.GestorArchivos;
import java.util.HashMap;

public class ControladorUsuario {
    private GestorArchivos gestorArchivos;
    public HashMap<String, Usuario> usuarios;

    public ControladorUsuario() {
        gestorArchivos = new GestorArchivos();
        usuarios = cargarUsuariosExistentes();
    }

    private HashMap<String, Usuario> cargarUsuariosExistentes() {
        HashMap<String, Usuario> usuariosCargados = gestorArchivos.cargarUsuario();
        if (usuariosCargados != null) {
            return usuariosCargados;
        } else {
            return new HashMap<>();
        }
    }

    public void crearUsuario(String nombreUsuario, String contraseniaUsuario, RolEnum tipoUsuario) {
        switch (tipoUsuario) {
            case ADMINISTRADOR -> {
                Usuario admin = new Administrador(nombreUsuario, contraseniaUsuario);
                usuarios.put(nombreUsuario, admin);
                gestorArchivos.guardarUsuario(usuarios);
            }
            case USUARIO -> {
                Usuario usuario = new UsuarioComun(nombreUsuario, contraseniaUsuario);
                usuarios.put(nombreUsuario, usuario);
                gestorArchivos.guardarUsuario(usuarios);
            }
            default -> {
                // Futuras implementaciones
            }
        }
    }

    public boolean validarUsuario(String nombreUsuario) {
        return usuarios.containsKey(nombreUsuario);
    }

    public boolean validarContrasenia(String nombreUsuario, String contraseniaUsuario) {
        Usuario usuario = usuarios.get(nombreUsuario);
        return usuario != null && usuario.getContrasenia().equals(contraseniaUsuario);
    }

    public Usuario obtenerUsuario(String nombreUsuario) {
        return usuarios.get(nombreUsuario);
    }
}
