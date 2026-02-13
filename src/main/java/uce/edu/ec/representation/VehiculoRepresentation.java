package uce.edu.ec.representation;

public class VehiculoRepresentation {
    private long id;
    private String chasis;
    private String marca;
    private String modelo;
    private String fechaFabricacion;
    private String fechaMatricula;

    public VehiculoRepresentation() {
    }

    public VehiculoRepresentation(long id, String chasis, String marca, String modelo, 
                                   String fechaFabricacion, String fechaMatricula) {
        this.id = id;
        this.chasis = chasis;
        this.marca = marca;
        this.modelo = modelo;
        this.fechaFabricacion = fechaFabricacion;
        this.fechaMatricula = fechaMatricula;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getChasis() {
        return chasis;
    }

    public void setChasis(String chasis) {
        this.chasis = chasis;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getFechaFabricacion() {
        return fechaFabricacion;
    }

    public void setFechaFabricacion(String fechaFabricacion) {
        this.fechaFabricacion = fechaFabricacion;
    }

    public String getFechaMatricula() {
        return fechaMatricula;
    }

    public void setFechaMatricula(String fechaMatricula) {
        this.fechaMatricula = fechaMatricula;
    }
}
