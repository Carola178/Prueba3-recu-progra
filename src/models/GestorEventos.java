
package models;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;


public class GestorEventos<T extends Evento> {
    private ArrayList<T> eventos = new ArrayList<>();
    
    
    public void agregar(T e){
        eventos.add(e);
    }
    
    public void eliminar(int indice){
        eventos.remove(indice);
    }
    
    public Evento obtener(int indice){
        return eventos.get(indice);
    }
    
//    public void limpiarElementos(){
//    
//    }
    
    public void mostrarTodos(){
        for(Evento e : eventos){
            System.out.println(e);
        }
    }
    
    public List<T> filtrar(Predicate<T> predic) {
        List<T> filtrados = new ArrayList<>();
        for (T e : eventos) {
            if (predic.test(e)) {
                filtrados.add(e);
            }
        }
        return filtrados;
    }    
    
    public List<Evento> filtrarPorFecha(LocalDate fecha){
        List<Evento> eventosFiltrados = new ArrayList<>();
        for(Evento e : eventos){
            if(e.getFecha() == fecha){
                eventosFiltrados.add(e);
            }
        }
        return eventosFiltrados;
    }
        
    public void ordenar(Comparator<Evento> comp) {
        eventos.sort(comp);
    }
    
    public void ordenarNatural(){
        Collections.sort(eventos);
    }
    
    public void ordenarPorNombre(){
        eventos.sort((e1, e2) -> e1.getNombre().compareToIgnoreCase(e2.getNombre()));
    }
    
    public static void guardarEventosCSV(List<? extends Evento> lista, String path){
        try(BufferedWriter escritor = new BufferedWriter(new FileWriter(path))){
            escritor.write(Evento.toHeaderCSV());
            escritor.newLine();
            
            
            for(Evento e : lista){
                escritor.write(e.toCSV());
                escritor.newLine();
            }
        }catch(IOException ex){
            System.out.println(ex.getMessage());
        }
    }
    
    public static List<Evento> cargarEventoCSV(String path){
        List<Evento> toReturn = new ArrayList<>();
        
        try(BufferedReader lector = new BufferedReader(new FileReader(path))){
            String linea;
            lector.readLine();
            while((linea = lector.readLine()) != null){
                String lineaLimpia = linea.trim();
                
                if(!lineaLimpia.isEmpty()){
                    toReturn.add(Evento.fromCSV(lineaLimpia));
                }
            }
        }catch(IOException ex){
            System.out.println(ex.getMessage());
        }
        return toReturn;
    }
    
    public static void serializarEventos(List<? extends Evento> lista, String path) {
        
        try(ObjectOutputStream serializador = new ObjectOutputStream(new FileOutputStream(path))){
            serializador.writeObject(lista);
        }catch(IOException ex){
            System.out.println(ex.getMessage());
        }
    }
    
    public static List<Evento> deserializarEventos(String path){
        List<Evento> toReturn = null;
        
        try(ObjectInputStream deser = new ObjectInputStream(new FileInputStream(path))){
            toReturn = (List<Evento>) deser.readObject();
        }
        catch(IOException | ClassNotFoundException ex){
            System.out.println(ex.getMessage());
            
        }return toReturn;
    }

}


