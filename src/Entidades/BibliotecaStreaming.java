/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author renat
 */
public class BibliotecaStreaming {
    private int capacidad;
    private Collection<Contenido> contenidos;

    public BibliotecaStreaming() {
        this.capacidad = 10;
        this.contenidos = new ArrayList<>();
    }

    public BibliotecaStreaming(int capacidad) {
        this.capacidad = capacidad;
        this.contenidos = new ArrayList<>();
    }

    
    private boolean sonIguales(Contenido c) {
        for (Contenido elemento : this.contenidos) {
           
            if (elemento.equals(c)) {
                return true;
            }
        }
        return false;
    }

 
    public void agregar(Contenido c) {
        if (c == null) {
            return;
        }
       
        if (this.contenidos.size() >= this.capacidad) {
            System.out.println("no hay espacio en biblioteca");
            return;
        }
        if (this.sonIguales(c)) {
            System.out.println("ya hay una copia en biblioteca");
            return;
        }
       
        this.contenidos.add(c);
    }

    private int getDuracionCanciones() {
        int total = 0;
        for (Contenido elemento : this.contenidos) {
            if (elemento instanceof Cancion) {
                total += elemento.duracion;
            }
        }
        return total;
    }

    private int getDuracionPodcasts() {
        int total = 0;
        for (Contenido elemento : this.contenidos) {
            if (elemento instanceof Podcast) {
                Publicitable p = (Publicitable) elemento;
                total += p.getDuracionConPublicidad();
            }
        }
        return total;
    }

    private int getDuracionTotal() {
        int total = 0;
        for (Contenido elemento : this.contenidos) {
            if (elemento instanceof Publicitable) {
                Publicitable p = (Publicitable) elemento;
                total += p.getDuracionConPublicidad();
            } else {
                total += elemento.duracion;
            }
        }
        return total;
    }

    private int getDuracionContenido(TipoContenido tipo) {
        if (tipo == TipoContenido.CANCIONES) {
            return this.getDuracionCanciones();
        }
        if (tipo == TipoContenido.PODCASTS) {
            return this.getDuracionPodcasts();
        }
        if (tipo == TipoContenido.TODOS) {
            return this.getDuracionTotal();
        }
        return 0;
    }

    private void ordenar() {

        List<Contenido> listaOrdenada = new ArrayList<>(this.contenidos);
        Collections.sort(listaOrdenada);
        this.contenidos = listaOrdenada;
    }

    @Override
    public String toString() {
   
        this.ordenar();
        String resultado = "Cantidad de contenidos: " + this.contenidos.size() ;
    

        for (Contenido elemento : this.contenidos) {
            resultado += elemento.toString() ;
        }
    
        resultado += "Total Canciones: " + this.getDuracionContenido(TipoContenido.CANCIONES) + "segundos";
        resultado += "Total Podcasts: " + this.getDuracionContenido(TipoContenido.PODCASTS) + "segundos";
        resultado += "Total Plataforma: " + this.getDuracionContenido(TipoContenido.TODOS) + "segundos";
    
        return resultado;
    }
}
