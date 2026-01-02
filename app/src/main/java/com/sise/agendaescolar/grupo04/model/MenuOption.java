package com.sise.agendaescolar.grupo04.model;

public class MenuOption {

    private String titulo;
    private int icono;

    public MenuOption(String titulo, int icono) {
        this.titulo = titulo;
        this.icono = icono;
    }

    // Getters
    public String getTitulo() { return titulo; }
    public int getIcono() { return icono; }

    // Setters
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setIcono(int icono) { this.icono = icono; }
}
