package Control;

public abstract class Usuario implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private String nombreUsuario;
    private String contraseniaUsuario;
    private RolEnum tipoUsuario;

    public Usuario(String nombreUsuario, String contraseniaUsuario, RolEnum tipoUsuario) {
        this.nombreUsuario = nombreUsuario.toLowerCase();
        this.contraseniaUsuario = contraseniaUsuario;
        this.tipoUsuario = tipoUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getContrasenia() {
        return contraseniaUsuario;
    }

    public RolEnum getTipoUsuario() {
        return tipoUsuario;
    }

    public String setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
        return nombreUsuario;
    }

    public String setContrasenia(String contraseniaUsuario) {
        this.contraseniaUsuario = contraseniaUsuario;
        return contraseniaUsuario;
    }

    public RolEnum setTipoUsuario(RolEnum tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
        return tipoUsuario;
    }

}
