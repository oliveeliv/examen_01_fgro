package com.upiiz.examen.modelo;

public class Hoteles {
    private int id;
    private String nombre;
    private String ciudad;
    private int estrellas;
    private String telefono;

    // 1. Constructor vacío (Obligatorio para Spring)
    public Hoteles() {
    }

    // 2. Constructor con parámetros (ESTO ES LO QUE FALTA)
    // Debe recibir: id, nombre, ciudad, estrellas y telefono
    public Hoteles(int id, String nombre, String ciudad, int estrellas, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.estrellas = estrellas;
        this.telefono = telefono;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public int getEstrellas() { return estrellas; }
    public void setEstrellas(int estrellas) { this.estrellas = estrellas; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}
