import java.util.*;
import java.io.*;

// Clase que gestiona las tareas
public class GestorTareas {

    private LinkedList<Tarea> lista; // Encapsulado (privado)

    // Constructor
    public GestorTareas() {
        this.lista = new LinkedList<>();
    }

    // Getter (opcional pero PRO)
    public LinkedList<Tarea> getLista() {
        return lista;
    }

    // Setter (no siempre necesario, pero correcto en POO)
    public void setLista(LinkedList<Tarea> lista) {
        this.lista = lista;
    }

    // ===== MÉTODOS =====

    public void agregarInicio(Tarea t) {
        lista.addFirst(t);
    }

    public void agregarFinal(Tarea t) {
        lista.addLast(t);
    }

    public void agregarEnPosicion(int index, Tarea t) {
        lista.add(index, t);
    }

    public void mostrar() {
        if (lista.isEmpty()) {
            System.out.println("No hay tareas");
            return;
        }

        for (Tarea t : lista) {
            System.out.println(t);
        }
    }

    public void eliminarCompletadas() {
        lista.removeIf(t -> t.isCompletada());
    }

    public void ordenar() {
        Collections.sort(lista, new Comparator<Tarea>() {

            @Override
            public int compare(Tarea t1, Tarea t2) {

                int p1 = t1.getPrioridad().ordinal();
                int p2 = t2.getPrioridad().ordinal();

                if (p1 != p2) {
                    return Integer.compare(p1, p2);
                }

                return t1.getFecha().compareTo(t2.getFecha());
            }
        });
    }

    public void guardarArchivo(String nombre) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(nombre))) {
            for (Tarea t : lista) {
                pw.println(t.toCSV());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar archivo");
        }
    }

    public void cargarArchivo(String nombre) {
        try (BufferedReader br = new BufferedReader(new FileReader(nombre))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] d = linea.split(",");

                Tarea t = new Tarea(
                    d[0],
                    java.time.LocalDate.parse(d[1]),
                    Prioridad.valueOf(d[2]),
                    Boolean.parseBoolean(d[3])
                );

                lista.add(t);
            }

        } catch (IOException e) {
            System.out.println("Archivo no encontrado");
        }
    }
}