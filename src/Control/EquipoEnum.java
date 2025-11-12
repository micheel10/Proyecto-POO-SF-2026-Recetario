package Control;

public enum EquipoEnum {
    CHIVAS("Club Deportivo Guadalajara", "Liga MX Varonil", "/Imagenes/chivas_logo.png"),
    CRUZ_AZUL("Cruz Azul", "Liga MX Varonil", "/Imagenes/cruz_azul_logo.png"),
    SANTOS("Santos Laguna", "Liga MX Varonil", "/Imagenes/santos_logo.png"),
    ATLAS("Atlas FC", "Liga MX Varonil", "/Imagenes/atlas_logo.png"),
    PACHUCA("CF Pachuca", "Liga MX Varonil", "/Imagenes/pachuca_logo.png"),

    CHIVAS_FEMENIL("Chivas Femenil", "Liga MX Femenil", "/Imagenes/chivas_logo.png"),
    TIGRES_FEMENIL("Tigres Femenil", "Liga MX Femenil", "/Imagenes/tigres_logo.png"),
    AMERICA_FEMENIL("América Femenil", "Liga MX Femenil", "/Imagenes/america_logo.png"),
    MONTERREY_FEMENIL("Rayadas del Monterrey", "Liga MX Femenil", "/Imagenes/monterrey_logo.png"),
    PUMAS_FEMENIL("Pumas Femenil", "Liga MX Femenil", "/Imagenes/pumas_logo.png");

    private final String nombreCompleto;
    private final String tipoLiga;
    private final String logo;

    EquipoEnum(String nombreCompleto, String tipoLiga, String logo) {
        this.nombreCompleto = nombreCompleto;
        this.tipoLiga = tipoLiga;
        this.logo = logo;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getTipoLiga() {
        return tipoLiga;
    }

    public String getlogo() {
        return logo;
    }
}
