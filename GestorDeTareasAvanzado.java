import java.util.*;


public class GestorDeTareasAvanzado {

    private static final Scanner scn = new Scanner(System.in);
    private static final ArrayList<Tarea> listaTareas = new ArrayList<>();
    private static final HashMap<String, Tarea> mapaTareas = new HashMap<>();
    private static int acumuladorPrioridades = 0;


    public static void main(String[] args){
        int opt;
        do {
            mostrarMenu();
            opt = Integer.parseInt(scn.nextLine());
            switch (opt){
                case 1 -> agregarTarea();
                case 2 -> listarTareas();
                case 3 -> buscarTarea();
                case 4 -> eliminarTarea();
                case 5 -> mostrarAcumulador();
                case 6 -> System.out.println("Saliendo del Programa");
                default -> System.out.println("Opcion Invalida");

            }

        }while (opt != 6);
    }

    public static void mostrarMenu(){
        System.out.println("\n=== Gestor de Tareas ===");
        System.out.println("1. Agregar Tarea");
        System.out.println("2. Listar Tareas");
        System.out.println("3. Buscar Tarea por ID");
        System.out.println("4. Eliminar Tarea por ID");
        System.out.println("5. Ver total acumulado de prioridades");
        System.out.println("6. Salir");
        System.out.println("Elige una opcion: ");
    }

    private static void agregarTarea(){
        System.out.print("ID de la tarea: ");
        var id = scn.nextLine();

        if (mapaTareas.containsKey(id)){
            System.out.println("Ya existe una tarea con ese ID");
            return;
        }

        System.out.println("Nombre de la tarea: ");
        var nombre = scn.nextLine();

        System.out.println("Prioridad (1 a 5): ");
        var prioridad = Integer.parseInt(scn.nextLine());

        if (prioridad < 1 || prioridad > 5){
            System.out.println("Prioridad invalida");
            return;
        }

        var nueva = new Tarea(nombre, prioridad);
        listaTareas.add(nueva);
        mapaTareas.put(id, nueva);
        acumuladorPrioridades += prioridad;

        System.out.println("Tarea agregada correctamente");
        System.out.println("Total acumulado de prioridades: " + acumuladorPrioridades);

    }

    private static void listarTareas(){
        if (mapaTareas.isEmpty()){
            System.out.println("No hay tareas para mostrar");
            return;
        }

        System.out.println("\n=== Tareas Registradas ===");

        mapaTareas.forEach((id, tarea) -> {
            System.out.println("ID: " + id + " - ");
            tarea.ejecutar();
        });

    }

    private static void buscarTarea(){
        System.out.print("Ingrese el ID de la tarea a buscar: ");
        var id = scn.nextLine();

        var t = mapaTareas.get(id);
        if (t != null){
            System.out.println("Tarea encontrada: ");
            t.ejecutar();
        }else {
            System.out.println("No existe una tarea con ese ID.");
        }
    }

    private static void eliminarTarea(){
        System.out.print("Ingrese el ID de la tarea a eliminar: ");
        var id = scn.nextLine();

        var eliminada = mapaTareas.remove(id);
        if (eliminada != null){
            listaTareas.remove(eliminada);
            acumuladorPrioridades -= eliminada.getPrioridad();
            System.out.println("Tarea eliminada correctamente");
            System.out.println("Total acumulado de prioridades actualizado: " + acumuladorPrioridades);
        }else {
            System.out.println("No existe una tarea con ese ID.");
        }
    }

    private static void mostrarAcumulador(){
        System.out.print("Acumulador de prioridades: " + acumuladorPrioridades);
    }
}
