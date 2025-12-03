
package models;

import java.io.Serializable;
import java.time.LocalDate;


public abstract class Evento  implements Comparable<Evento>,Serializable{
    private int id;
    private String nombre;
    private LocalDate fecha;

    public Evento(int id, String nombre, LocalDate fecha) {
        this.id = id;
        this.nombre = nombre;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFecha() {
        return fecha;
    }
    
    public String toCSV(){
        return id + "," + nombre + "," + fecha + ",";
    }
    
    public static String toHeaderCSV(){
        return "id,nombre,fecha";
    }
    
    public static Evento fromCSV(String EventoCSV){
        if(EventoCSV.endsWith("\n")){
            EventoCSV = EventoCSV.substring(0, EventoCSV.length() - 1);
        }
        String[] datos = EventoCSV.split(",");
        return new EventoMusical(Integer.parseInt(datos[0]), datos[1], LocalDate.parse(datos[2]), datos[3], GeneroMusical.valueOf(datos[4]));
    }

    @Override
    public String toString() {
        return "Evento{" + "id=" + id + ", nombre=" + nombre + ", fecha=" + fecha + '}';
    }
    
    
    
}
