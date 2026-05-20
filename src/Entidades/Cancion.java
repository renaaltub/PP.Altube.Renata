/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author renat
 */

public class Cancion extends Contenido implements Publicitable {
   
    private GeneroMusical generoMusical;
    private CalidadAudio calidadAudio;

    public Cancion(String titulo, int duracion, Artista artista, GeneroMusical generoMusical, CalidadAudio calidadAudio) {
      
        super(titulo, duracion, artista);
        this.generoMusical = generoMusical;
        this.calidadAudio = calidadAudio;
    }

    @Override
    public int getDuracionConPublicidad() {
        if (this.calidadAudio == CalidadAudio.BAJA) {
            return this.duracion + 30;
        }
        if (this.calidadAudio == CalidadAudio.MEDIA) {
            return this.duracion + 20;
        }
        return this.duracion;
    }

  

    @Override
    public String toString() {
        return "genero:" + this.generoMusical + "calidad:" + this.calidadAudio + "duracion publicidad = " + this.getDuracionConPublicidad() +  "segundos";
    }

 
    @Override
    public boolean equals(Object obj) {
      
        if (!super.equals(obj)) {
            return false;
        }
        Cancion otraCancion = (Cancion) obj;
        return this.generoMusical == otraCancion.generoMusical;
    }
}
