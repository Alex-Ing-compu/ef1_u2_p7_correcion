package ec.edu.uce.paquete.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="auditoria")
public class Auditoria {

    @Id
    @SequenceGenerator(name = "seq_auditoria", sequenceName = "seq_auditoria_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_auditoria")

    @Column(name = "audi_id")
    private Integer id;
    @Column(name = "audi_nombre_metodo")
    private String nombreMetodo;
    @Column(name = "audi_fecha_ejecucion")
    private LocalDateTime fechaEjecucion;
    @Column(name = "audi_duracion_ejecucion")
    private Integer duracionEjecucion;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreMetodo() {
        return nombreMetodo;
    }

    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }

    public LocalDateTime getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(LocalDateTime fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }

    public Integer getDuracionEjecucion() {
        return duracionEjecucion;
    }

    public void setDuracionEjecucion(Integer duracionEjecucion) {
        this.duracionEjecucion = duracionEjecucion;
    }

    @Override
    public String toString() {
        return "Auditoria [id=" + id + ", nombreMetodo=" + nombreMetodo + ", fechaEjecucion=" + fechaEjecucion
                + ", duracionEjecucion=" + duracionEjecucion + "]";
    }

    

}
