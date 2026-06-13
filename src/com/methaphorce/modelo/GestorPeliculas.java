package com.methaphorce.modelo;

import java.util.ArrayList;
import java.util.List;

public class GestorPeliculas {
    private List<Pelicula> peliculas;

    public GestorPeliculas(){
        this.peliculas=new ArrayList<>();
    }

    public void agregarPelicula(Pelicula pelicula){
        peliculas.add(pelicula);
    }
    public void eliminarPelicula(int id){
        for (Pelicula peli: peliculas) {
            if ( peli.getIdPelicula() == id) {
                peliculas.remove(peli);
                break;
            }
        }
    }
    public List<Pelicula> obtenerPeliculas(){
        return peliculas;
    }
    public List<Pelicula> obtenerPeliculasDisponibles(){
        List<Pelicula>disponibles=new ArrayList<>();
        for (Pelicula peli:this.peliculas){
            if (peli.isDisponible()){
                disponibles.add(peli);
            }
        }
        return disponibles;
    }
    public List<Pelicula> obtenerPeliculasNoDisponibles(){
        List<Pelicula> noDisponibles=new ArrayList<>();
        for (Pelicula peli:this.peliculas){
            if (!peli.isDisponible()){
                noDisponibles.add(peli);
            }
        }
        return noDisponibles;
    }
    public void marcarPeliculaComoDisponible(int id){
        for (Pelicula peli: peliculas) {
            if ( peli.getIdPelicula() == id) {
                peli.setDisponible(true);
                break;
            }
        }
    }
}
