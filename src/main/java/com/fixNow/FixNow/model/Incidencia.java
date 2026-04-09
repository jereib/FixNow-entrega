package com.fixNow.FixNow.model;

//importaciones de Entity, Id y NotBlank para base de datos
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

//importacion de Date para usarlo en fechas
import java.util.Date;

//se crea la entidad llamada incidencia
@Entity
public class Incidencia {
    //atributo primario para identificar y llamar cada incidencia
    @Id
    private Integer id;

    //ahora con Notblank indicara que es obligatorio que estos atributos no esten vacios, excepto la fecha que es opcional
    @NotBlank
    private String titulo;

    @NotBlank
    private String descripcion;

    @NotBlank
    private String estado;

    @NotBlank
    private String prioridad;

    @NotBlank
    private String usuarioReportante;

    private Date fechaRegistro;

    //constructor vacio
    public Incidencia() {
    }

    //constructor con los atributos
    public Incidencia(Integer id, String titulo, String descripcion, String estado, String prioridad, String usuarioReportante, Date fechaRegistro) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = estado;
        this.prioridad = prioridad;
        this.usuarioReportante = usuarioReportante;
        this.fechaRegistro = fechaRegistro;
    }

    //getter and setter de los atributos
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getUsuarioReportante() {
        return usuarioReportante;
    }

    public void setUsuarioReportante(String usuarioReportante) {
        this.usuarioReportante = usuarioReportante;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
