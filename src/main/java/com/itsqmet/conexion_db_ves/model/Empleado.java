package com.itsqmet.conexion_db_ves.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "empleados")
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El campo nombre no puede estar vacio")
    @Size(min = 5, max = 15, message = "El nombre no cumple con el rango de caracteres de 5-15")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "El campo apellido no puede estar vacio")
    @Size(min = 5, max = 15, message = "El apellido no cumple con el rango de caracteres de 5-15")
    @Column(nullable = false)
    private String apellido;

    @NotBlank(message = "La descripción no puede estar vacía")
    @Size(max = 500, message = "La descripción no puede superar 500 caracteres")
    private String direccion;

    @NotBlank(message = "La cédula no puede estar vacía")
    @Size(min = 10, max = 10, message = "La cédula debe tener 10 dígitos")
    @Column(nullable = false)
    private String cedula;

    public Empleado() {
    }

    public Empleado(String apellido, String cedula, String direccion, Long id, String nombre) {
        this.apellido = apellido;
        this.cedula = cedula;
        this.direccion = direccion;
        this.id = id;
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}