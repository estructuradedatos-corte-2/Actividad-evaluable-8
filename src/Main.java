import java.time.LocalDate;
import java.util.Scanner;

// Clase principal que ejecuta el programa
public class Main {

    public static void main(String[] args) {

        GestorTareas gestor = new GestorTareas(); // Crea el gestor
        Scanner sc = new Scanner(System.in);      // Permite leer datos

        gestor.cargarArchivo("tareas.csv"); // Carga tareas al iniciar

        int opcion;

        do {
            System.out.println("\n1. Agregar tarea");
            System.out.println("2. Mostrar tareas");
            System.out.println("3. Ordenar tareas");
            System.out.println("4. Eliminar completadas");
            System.out.println("5. Guardar");
            System.out.println("6. Salir");

            opcion = sc.nextInt();
            sc.nextLine(); // Limpia buffer

            switch (opcion) {

                case 1:
                    System.out.print("Descripcion: ");
                    String desc = sc.nextLine();

                    System.out.print("Fecha (YYYY-MM-DD): ");
                    LocalDate fecha = LocalDate.parse(sc.nextLine());

                    System.out.print("Prioridad (ALTA, MEDIA, BAJA): ");
                    Prioridad p = Prioridad.valueOf(sc.nextLine().toUpperCase());

                    // Crea y agrega la tarea
                    gestor.agregarFinal(new Tarea(desc, fecha, p, false));
                    break;

                case 2:
                    gestor.mostrar();
                    break;

                case 3:
                    gestor.ordenar();
                    System.out.println("Tareas ordenadas");
                    break;

                case 4:
                    gestor.eliminarCompletadas();
                    System.out.println("Completadas eliminadas");
                    break;

                case 5:
                    gestor.guardarArchivo("tareas.csv");
                    System.out.println("Guardado exitoso");
                    break;
            }

        } while (opcion != 6);

        sc.close(); // Cierra el scanner
    }
}