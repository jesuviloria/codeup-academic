package com.codeup.academic.domain;

public class Course {
    private final String codigo;
    private String nombre;

    public Course(String codigo, String nombre) {
        if (codigo == null || codigo.isBlank()) throw new IllegalArgumentException("código requerido");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("nombre requerido");
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
}