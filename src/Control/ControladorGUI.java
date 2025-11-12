package Control;

import GUI.InicioSesionGUI;
import GUI.RegistroGUI;
import GUI.TarjetaGUI;
import GUI.AlbumGUI;
import GUI.AdminGUI;

public class ControladorGUI {
    private InicioSesionGUI inicioSesion;
    private RegistroGUI registro;
    private AlbumGUI album;
    private AdminGUI adminPanel;
    private ControladorPrincipal controladorPrincipal;
    private Usuario usuarioAdmin;
    
    public void setUsuarioAdmin(Usuario usuario) {
        this.usuarioAdmin = usuario;
    }
    
    public void mostrarAdminPanel(){
        if(adminPanel == null){
            adminPanel = new AdminGUI(controladorPrincipal, usuarioAdmin);
        }
        adminPanel.setVisible(true);
    }

    public void ocultarAdminPanel(){
        if(adminPanel != null){
            adminPanel.setVisible(false);
        }
    }

    public ControladorGUI(ControladorPrincipal controladorPrincipal) {
        this.controladorPrincipal = controladorPrincipal;
    }

    public void mostrarInicioSesion(){
        if(inicioSesion == null){
            inicioSesion = new InicioSesionGUI(controladorPrincipal);
        }
        inicioSesion.setVisible(true);
    }

    public void ocultarInicioSesion(){
        if(inicioSesion != null){
            inicioSesion.setVisible(false);
            inicioSesion.limpiarCampos();
        }
    }

    public void mostrarRegistro(){
        if(registro == null){
            registro = new RegistroGUI(controladorPrincipal);
        }
        registro.setVisible(true);
    }

    public void ocultarRegistro(){
        if(registro != null){
            registro.setVisible(false);
            registro.limpiarCampos();
        }
    }

    public void mostrarTarjetaJugador(TarjetaJugador tarjeta){
        if(tarjeta != null){
            TarjetaGUI tarjetaGUI = new TarjetaGUI(tarjeta);
            tarjetaGUI.setVisible(true);
        }
    }

    public void mostrarAlbum(Usuario usuario){
        if(usuario != null){
            if(album == null || !album.isVisible()){
                album = new AlbumGUI(usuario, controladorPrincipal);
            }
            album.setVisible(true);
        }
    }

    public void ocultarAlbum(){
        if(album != null){
            album.setVisible(false);
        }
    }
    
    public void recargarAlbum() {
        if(album != null && album.isVisible()) {
            album.recargarAlbum();
        }
    }

    public AlbumGUI getAlbum() {
        return album;
    }
}
