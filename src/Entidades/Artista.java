/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author renat
 */
public class Artista {
   private String nombre;
   private String apellido;
   private String paisNacimiento;

    public Artista(String nombre, String apellido, String paisNacimiento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.paisNacimiento = paisNacimiento;
    }
    
    public static boolean sonIguales(Artista art1, Artista art2){
        if(art1 == null || art2 == null){return false;}
        return art1.nombre.equals(art2.nombre) && art1.apellido.equals(art2.apellido) && art1.paisNacimiento.equals(art2.paisNacimiento); 
  
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getApellido() {
        return this.apellido;
    }

    public String getArtista(){
    return this.nombre + " " + this.getApellido() + "" + this.paisNacimiento;
    }
}
