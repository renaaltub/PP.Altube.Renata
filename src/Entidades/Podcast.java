/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author renat
 */
public class Podcast extends Contenido implements Publicitable {
    private TipoPodcast tipoPodcast;
    
    public Podcast(String titulo, int duracion, Artista artista, TipoPodcast tipoPodcast) {
        super(titulo, duracion, artista);
        this.tipoPodcast = tipoPodcast;
    }

    public Podcast(String titulo, int duracion, String nombreArtista, String apellidoArtista, String paisArtista, TipoPodcast tipoPodcast) {
        super(titulo, duracion, nombreArtista, apellidoArtista, paisArtista);
        this.tipoPodcast = tipoPodcast;
    }
    
    @Override
    public int getDuracionConPublicidad() {
        if (this.tipoPodcast == TipoPodcast.TECNOLOGIA) {
            return this.duracion + 60;
        }
        if (this.tipoPodcast == TipoPodcast.ENTRETENIMIENTO) {
            return this.duracion + 45;
        }
        if (this.tipoPodcast == TipoPodcast.EDUCACION) {
            return this.duracion + 20;
        }
        return this.duracion;
    }

    @Override
    public String toString() {
        return "Podcast{" + "tipoPodcast=" + this.tipoPodcast + "duracion publicidad = " + this.getDuracionConPublicidad() +  '}';
    }


    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        
        Podcast otroPodcast = (Podcast) obj;
        return this.tipoPodcast == otroPodcast.tipoPodcast;
    }
}

