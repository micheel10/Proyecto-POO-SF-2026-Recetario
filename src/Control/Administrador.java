package Control;

public class Administrador extends Usuario {

    public Administrador(String nombreUsuario, String contraseniaUsuario) {
        super(nombreUsuario, contraseniaUsuario, RolEnum.ADMINISTRADOR);

    }

}
