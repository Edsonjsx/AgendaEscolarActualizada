package com.sise.agendaescolar.grupo04.model;

public class Apunte {

    private int id;
    private String titulo;
    private String contenido;
    private String fecha;

    private Curso curso;

    public Apunte() {
    }

    public Apunte(String titulo, String contenido, String fecha, Curso curso) {
        this.titulo = titulo;
        this.contenido = contenido;
        this.fecha = fecha;
        this.curso = curso;
    }

    public Apunte(int id, String titulo, String contenido, String fecha, Curso curso) {
        this.id = id;
        this.titulo = titulo;
        this.contenido = contenido;
        this.fecha = fecha;
        this.curso = curso;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    @Override
    public String toString() {
        return "Apunte{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", contenido='" + contenido + '\'' +
                ", fecha='" + fecha + '\'' +
                ", curso=" + (curso != null ? curso.getNombre() : "null") +
                '}';
    }

}