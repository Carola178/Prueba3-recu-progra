
package models;

import java.time.LocalDate;


public class EventoMusical extends Evento implements Comparable<Evento>{
    private String artista;
    private GeneroMusical genero;

    public EventoMusical(int id, String nombre, LocalDate fecha, String artista, GeneroMusical genero) {
        super(id, nombre, fecha);
        this.artista = artista;
        this.genero = genero;
    }

    public String getArtista() {
        return artista;
    }

    public GeneroMusical getGenero() {
        return genero;
    }
    
    
    public static EventoMusical fromCSV(String EventoMusicalCSV){
        if(EventoMusicalCSV.endsWith("\n")){
            EventoMusicalCSV = EventoMusicalCSV.substring(0, EventoMusicalCSV.length() - 1);
        }
        String[] datos = EventoMusicalCSV.split(",");
        return new EventoMusical(Integer.parseInt(datos[0]), datos[1], LocalDate.parse(datos[2]), datos[3], GeneroMusical.valueOf(datos[4]));
    }
    
    @Override
    public int compareTo(Evento e) {
        return super.getFecha().compareTo(e.getFecha());
    }
    
    @Override
    public String toCSV(){
        return super.toCSV() + artista + "," + genero;
    }
    
    
    public static String toHeaderCSV(){
        return Evento.toHeaderCSV() + "artista,genero\n";
    }
    
}

 
