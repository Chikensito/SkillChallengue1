package com.methaphorce.modelo;

public class Pelicula {

   private int idPelicula;
   private String nombre;
   private boolean disponible;

    public Pelicula() {
    }

    public Pelicula(int idPelicula, String nombre, boolean disponible) {
        this.idPelicula = idPelicula;
        this.nombre = nombre;
        this.disponible = disponible;
    }

    public int getIdPelicula() {
        return idPelicula;
    }

    public void setIdPelicula(int idPelicula) {
        this.idPelicula = idPelicula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "Pelicula{" +
                "idPelicula=" + idPelicula +
                ", nombre='" + nombre + '\'' +
                ", disponible=" + disponible +
                '}';
    }

}
