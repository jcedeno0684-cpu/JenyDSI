package com.utm.refugio_backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * Entidad JPA que representa un rescate animal dentro del refugio.
 */
@Entity
@Table(name = "rescates")
public class Rescate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Column(nullable = false)
    private String titulo;

    @NotBlank(message = "La descripción es obligatoria")
    @Column(nullable = false, length = 1000)
    private String descripcion;

    @NotBlank(message = "La categoría es obligatoria")
    @Pattern(
        regexp = "^(Perro|Gato|Silvestre)$",
        message = "La categoría debe ser: Perro, Gato o Silvestre"
    )
    @Column(nullable = false)
    private String categoria;

    @NotBlank(message = "La urgencia es obligatoria")
    @Pattern(
        regexp = "^(Alta|Media|Baja)$",
        message = "La urgencia debe ser: Alta, Media o Baja"
    )
    @Column(nullable = false)
    private String urgencia;

    @NotBlank(message = "El estado es obligatorio")
    @Pattern(
        regexp = "^(Rescatado|En Tratamiento|En Adopción|Adoptado)$",
        message = "El estado debe ser: Rescatado, En Tratamiento, En Adopción o Adoptado"
    )
    @Column(nullable = false)
    private String estado = "Rescatado";

    // Constructor vacío requerido por JPA
    public Rescate() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getUrgencia() {
        return urgencia;
    }

    public void setUrgencia(String urgencia) {
        this.urgencia = urgencia;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
