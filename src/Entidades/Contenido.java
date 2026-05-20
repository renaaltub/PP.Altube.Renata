/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.util.Random;

/**
 *
 * @author renat
 */
public abstract class Contenido implements Comparable<Contenido> {
    protected String titulo; 
    protected int duracion;
    protected Artista artista;
    protected int likes; 
    
    private static Random generadorLikes;

    public Contenido(String titulo, int duracion, Artista artista) {
        this.artista = artista;
        this.titulo = titulo;
        this.duracion = duracion;
        this.likes = 0;
    }
    
    public Contenido(String titulo, int duracion, String nombreArtista,
                     String apellidoArtista, String paisArtista){
       this.titulo = titulo;
       this.duracion = duracion;        
       this(titulo, duracion,new Artista(nombreArtista, apellidoArtista, paisArtista));
    } 

    static {Contenido.generadorLikes = new Random();}

    public int getLikes() {
        if (this.likes == 0){
        this.likes = Contenido.generadorLikes.nextInt(1000000);
        }
        return this.likes;
    }
    
    private static String mostrar(Contenido contenido){
        if(contenido == null){return "";}
        return "titulo" + contenido.titulo + 
                "artista" + contenido.artista.getArtista() 
                + "duracion basica" + contenido.duracion 
                + "segundos" + "likes:" + contenido.getLikes();
    }
    
    private static boolean sonIguales(Contenido contenido1, Contenido contenido2){
        if (contenido1 == null || contenido2 == null){return false;}
        return contenido1.titulo.equals(contenido2.titulo) 
                && Artista.sonIguales(contenido1.artista, contenido2.artista);
    }
    
    @Override
    public boolean equals(Object obj){
        if (obj == null || !(obj instanceof Contenido)){return false;}
        Contenido o = (Contenido) obj;
        return Contenido.sonIguales(this, o);
    }

    @Override
    public String toString() {
        return Contenido.mostrar(this);
    }

    @Override
    public int compareTo(Contenido o) {
       if (o == null ){return 1;}
       int porApellido = this.artista.getApellido().compareTo(o.artista.getApellido());
       if (porApellido != 0){return porApellido;}
       
       int porNombre = this.artista.getNombre().compareTo(o.artista.getNombre());
       if (porNombre != 0){return porNombre;}
       
       return this.titulo.compareTo(o.titulo);
      
    }
    
    
    
}
