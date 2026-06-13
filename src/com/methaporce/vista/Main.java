package com.methaporce.vista;


import com.methaphorce.modelo.GestorPeliculas;
import com.methaphorce.modelo.Pelicula;

public class Main {
    public static void main(String[] args) {
        GestorPeliculas gestor=new GestorPeliculas();

        Pelicula pelicula1=new Pelicula(1,"Backrooms",true);
        Pelicula pelicula2=new Pelicula(2,"The amazing digital circus",true);
        Pelicula pelicula3=new Pelicula(3,"Scary movie",false);
        Pelicula pelicula4=new Pelicula(4,"The Batman",false);

        gestor.agregarPelicula(pelicula1);
        gestor.agregarPelicula(pelicula2);
        gestor.agregarPelicula(pelicula3);
        gestor.agregarPelicula(pelicula4);

        System.out.println("Cines Don Pollo ofrece las siguientes peliculas"
                +gestor.obtenerPeliculas());
        gestor.marcarPeliculaComoDisponible(3);
        gestor.eliminarPelicula(1);
        System.out.println("Peliculas no disponibles:"+gestor.obtenerPeliculasNoDisponibles());
        System.out.println("Cines Don Pollo ofrece las siguientes peliculas"
                +gestor.obtenerPeliculas());
    }
}