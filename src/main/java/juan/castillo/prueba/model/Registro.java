package juan.castillo.prueba.model;

public class Registro {
    private int idRegistro;
    private int idCategoria;
    private String nombreCategoria;
    private String documentoCodigo;
    private String nombreCompleto;
    private String correoContacto;
    private String tipoSeleccion;
    private boolean destacado;
    private boolean activo;

    public Registro() {
    }

    public Registro(int idRegistro, int idCategoria, String nombreCategoria, String documentoCodigo,
                    String nombreCompleto, String correoContacto, String tipoSeleccion,
                    boolean destacado, boolean activo) {
        this.idRegistro = idRegistro;
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
        this.documentoCodigo = documentoCodigo;
        this.nombreCompleto = nombreCompleto;
        this.correoContacto = correoContacto;
        this.tipoSeleccion = tipoSeleccion;
        this.destacado = destacado;
        this.activo = activo;
    }

    public int getIdRegistro() { return idRegistro; }
    public void setIdRegistro(int idRegistro) { this.idRegistro = idRegistro; }

    public int getIdCategoria() { return idCategoria; }
    public void setIdCategoria(int idCategoria) { this.idCategoria = idCategoria; }

    public String getNombreCategoria() { return nombreCategoria; }
    public void setNombreCategoria(String nombreCategoria) { this.nombreCategoria = nombreCategoria; }

    public String getDocumentoCodigo() { return documentoCodigo; }
    public void setDocumentoCodigo(String documentoCodigo) { this.documentoCodigo = documentoCodigo; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getCorreoContacto() { return correoContacto; }
    public void setCorreoContacto(String correoContacto) { this.correoContacto = correoContacto; }

    public String getTipoSeleccion() { return tipoSeleccion; }
    public void setTipoSeleccion(String tipoSeleccion) { this.tipoSeleccion = tipoSeleccion; }

    public boolean isDestacado() { return destacado; }
    public void setDestacado(boolean destacado) { this.destacado = destacado; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}

