package practica2.recu;

import appConfig.RutasArchivos;
import java.time.LocalDate;
import java.util.List;
import models.EventoMusical;
import models.GeneroMusical;
import models.GestorEventos;
import models.Evento;

public class Practica2Recu {

    public static void main(String[] args) { 
        try { 
            // Crear instancia del gestor 
            GestorEventos<EventoMusical> gestor = new GestorEventos<>(); 

            // Agregar eventos musicales 
            gestor.agregar(new EventoMusical(1, "Concierto de Rock", LocalDate.of(2024, 12, 10), "Band XYZ", GeneroMusical.ROCK)); 
            gestor.agregar(new EventoMusical(2, "Festival de Jazz", LocalDate.of(2024, 11, 20), "Jazz Masters", GeneroMusical.JAZZ)); 
            gestor.agregar(new EventoMusical(3, "Fiesta Electrónica", LocalDate.of(2024, 12, 5), "DJ Beat", GeneroMusical.ELECTRONICA)); 
            gestor.agregar(new EventoMusical(4, "Recital de Pop", LocalDate.of(2025, 1, 15), "Pop Stars", GeneroMusical.POP)); 

            // Mostrar eventos agregados 
            System.out.println("Eventos iniciales:"); 
            gestor.mostrarTodos(); 

            // Filtrar eventos por género 
            System.out.println("\nFiltrar por género: ROCK"); 
            List<EventoMusical> rockEventos = gestor.filtrar(e -> e.getGenero() == GeneroMusical.ROCK); 
            rockEventos.forEach(System.out::println); 

            // Filtrar eventos por rango de fechas 
            System.out.println("\nFiltrar por rango de fechas (2024-12-01 a 2024-12-31):"); 
            List<EventoMusical> rangoFechas = gestor.filtrar(
                e -> !e.getFecha().isBefore(LocalDate.of(2024, 12, 1)) &&
                     !e.getFecha().isAfter(LocalDate.of(2024, 12, 31))
            );
            rangoFechas.forEach(System.out::println); 

            // Ordenar eventos por nombre 
            System.out.println("\nEventos ordenados por nombre:"); 
            gestor.ordenar((e1, e2) -> e1.getNombre().compareToIgnoreCase(e2.getNombre()));
            gestor.mostrarTodos(); 

            // Ordenar eventos por fecha 
            System.out.println("\nEventos ordenados por fecha:"); 
            gestor.ordenar((e1, e2) -> e1.getFecha().compareTo(e2.getFecha()));
            gestor.mostrarTodos(); 

            // ============================
            // SERIALIZAR Y DESERIALIZAR
            // ============================
            System.out.println("\nSerializando en archivo binario...\n");
            GestorEventos.serializarEventos(gestor.filtrar(e -> true), RutasArchivos.getRutaBINString());

            GestorEventos<EventoMusical> gestorBinario = new GestorEventos<>();
            List<Evento> eventosBinarios = GestorEventos.deserializarEventos(RutasArchivos.getRutaBINString());

            System.out.println("Eventos cargados desde archivo binario:");
            if (eventosBinarios != null) {
                eventosBinarios.forEach(System.out::println);
            }

            // ============================
            // CSV: GUARDAR Y CARGAR
            // ============================
            System.out.println("\nGuardando en CSV...\n");
            GestorEventos.guardarEventosCSV(gestor.filtrar(e -> true), RutasArchivos.getRutaCSVString());

            GestorEventos<EventoMusical> gestorCSV = new GestorEventos<>();
            List<Evento> eventosCSV = GestorEventos.cargarEventoCSV(RutasArchivos.getRutaCSVString());

            System.out.println("Eventos cargados desde CSV:");
            eventosCSV.forEach(System.out::println);

            // ============================
            // ELIMINAR EVENTO
            // ============================
            System.out.println("\nEliminar evento con índice 1:");
            gestor.eliminar(1);
            gestor.mostrarTodos();

        } catch (Exception ex) { 
            System.out.println("Error: " + ex.getMessage()); 
        } 
    } 
}
 


