import java.time.LocalDate;

// Clase que representa una tarea
public class Tarea {

    private String descripcion;     // Atributo privado
    private LocalDate fecha;        // Atributo privado
    private Prioridad prioridad;    // Atributo privado
    private boolean completada;     // Atributo privado

    // Constructor
    public Tarea(String descripcion, LocalDate fecha, Prioridad prioridad, boolean completada) {
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.prioridad = prioridad;
        this.completada = completada;
    }

    // ===== GETTERS =====

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public boolean isCompletada() {
        return completada;
    }

    // ===== SETTERS =====

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setPrioridad(Prioridad prioridad) {
        this.prioridad = prioridad;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }

    // Convierte a CSV
    public String toCSV() {
        return descripcion + "," + fecha + "," + prioridad + "," + completada;
    }

    // Mostrar en consola
    @Override
    public String toString() {
        return "[" + prioridad + "] " + descripcion + " - " + fecha +
               " (" + (completada ? "Completada" : "Pendiente") + ")";
    }
}