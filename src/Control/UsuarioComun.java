package Control;

public class UsuarioComun extends Usuario {

    public UsuarioComun(String nombreUsuario, String contraseniaUsuario) {
        super(nombreUsuario, contraseniaUsuario, RolEnum.USUARIO);
    }

}
