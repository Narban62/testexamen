package uce.edu.ec.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculo")
//quiero que se genere la sequencia de id automaticamente
@SequenceGenerator(name = "vehiculo_seq", sequenceName = "vehiculo_seq", allocationSize = 1)
public class Vehiculo {


    @Id
    @SequenceGenerator(name = "vehiculo_seq", sequenceName = "vehiculo_seq", allocationSize = 1)
    private long id;
    private String chasis;
    private String marca;
    private String modelo;
    //fecha de fabricacion
    private String fechaFabricacion;
    //fecha de matricula
    private String fechaMatricula;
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
