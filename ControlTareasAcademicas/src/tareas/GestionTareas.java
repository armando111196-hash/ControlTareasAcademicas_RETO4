package tareas;

import java.util.ArrayList;
import java.util.Stack;
import java.util.Collections;
import java.util.Scanner;

public class GestionTareas {
    // Estructuras de datos lineales utilizadas
    private ArrayList<Tarea> listaTareas = new ArrayList<>(); // Lista general
    private Stack<Tarea> pilaCompletadas = new Stack<>();      // Historial (LIFO)
    private Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        GestionTareas app = new GestionTareas();
        app.ejecutarMenu();
    }

    public void ejecutarMenu() {
        int opcion = 0;
        do {
            System.out.println("\n=======================================");
            System.out.println("     CONTROL DE TAREAS ACADÉMICAS     ");
            System.out.println("=======================================");
            System.out.println("1. Registrar nueva tarea");
            System.out.println("2. Buscar tarea por código");
            System.out.println("3. Ordenar tareas pendientes por prioridad");
            System.out.println("4. Marcar tarea como completada");
            System.out.println("5. Mostrar historial completo de completadas");
            System.out.println("6. Mostrar ÚLTIMA tarea completada (Peek)");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción (1-7): ");

            try {
                opcion = sc.nextInt();
                sc.nextLine(); // Limpiar el buffer

                switch (opcion) {
                    case 1 -> registrarTarea();
                    case 2 -> buscarTarea();
                    case 3 -> ordenarPorPrioridad();
                    case 4 -> marcarCompletada();
                    case 5 -> mostrarHistorialCompletadas();
                    case 6 -> mostrarUltimaCompletada();
                    case 7 -> System.out.println("Saliendo del gestor de tareas...");
                    default -> System.out.println("Opción inválida.");
                }
            } catch (Exception e) {
                System.out.println("Error: Ingrese un número válido.");
                sc.nextLine();
                opcion = 0;
            }
        } while (opcion != 7);
    }

    // 1. Registrar tareas en la lista
    private void registrarTarea() {
        System.out.print("Ingrese código de la tarea (ej: T1): ");
        String codigo = sc.nextLine();
        System.out.print("Ingrese descripción: ");
        String desc = sc.nextLine();
        System.out.print("Ingrese prioridad (1=Alta, 2=Media, 3=Baja): ");
        int prioridad = sc.nextInt();
        sc.nextLine(); // Limpiar buffer

        listaTareas.add(new Tarea(codigo, desc, prioridad));
        System.out.println("-> Tarea registrada exitosamente en la lista.");
    }

    // 2. Buscar una tarea por código (Búsqueda secuencial)
    private void buscarTarea() {
        System.out.print("Ingrese el código de la tarea a buscar: ");
        String codigoBusqueda = sc.nextLine();
        boolean encontrada = false;

        for (Tarea t : listaTareas) {
            if (t.getCodigo().equalsIgnoreCase(codigoBusqueda)) {
                System.out.println("\n-> [TAREA ENCONTRADA]:");
                System.out.println(t);
                encontrada = true;
                break;
            }
        }
        if (!encontrada) {
            System.out.println("-> No se encontró ninguna tarea activa con ese código.");
        }
    }

    // 3. Ordenar las tareas por prioridad
    private void ordenarPorPrioridad() {
        if (listaTareas.isEmpty()) {
            System.out.println("-> No hay tareas pendientes para ordenar.");
            return;
        }
        // Aplica el ordenamiento Collections.sort usando el compareTo de la clase Tarea
        Collections.sort(listaTareas);
        System.out.println("\n--- Tareas Ordenadas por Prioridad (Mayor a Menor urgencia) ---");
        for (Tarea t : listaTareas) {
            System.out.println(t);
        }
    }

    // 4 y 5. Marcar como completada y guardar en la pila (Stack)
    private void marcarCompletada() {
        System.out.print("Ingrese el código de la tarea que terminó: ");
        String codigo = sc.nextLine();
        Tarea tareaEncontrada = null;

        // Buscar secuencialmente la tarea en la lista de pendientes
        for (Tarea t : listaTareas) {
            if (t.getCodigo().equalsIgnoreCase(codigo)) {
                tareaEncontrada = t;
                break;
            }
        }

        if (tareaEncontrada != null) {
            // Modificar estado
            tareaEncontrada.setEstado("Completada");
            
            // Guardar en la pila (push)
            pilaCompletadas.push(tareaEncontrada);
            
            // Remover de la lista general para que no aparezca como pendiente
            listaTareas.remove(tareaEncontrada);
            
            System.out.println("-> ¡Felicidades! Tarea completada y guardada en el historial (Pila).");
        } else {
            System.out.println("-> No se encontró la tarea o ya fue completada previamente.");
        }
    }

    // Mostrar el historial de la pila completo
    private void mostrarHistorialCompletadas() {
        if (pilaCompletadas.isEmpty()) {
            System.out.println("-> Aún no has completado ninguna tarea.");
            return;
        }
        System.out.println("\n--- Historial de Tareas Completadas (Últimas arriba) ---");
        for (int i = pilaCompletadas.size() - 1; i >= 0; i--) {
            System.out.println(pilaCompletadas.get(i));
        }
    }

    // 6. Mostrar la última tarea completada sin sacarla de la pila (Peek)
    private void mostrarUltimaCompletada() {
        if (pilaCompletadas.isEmpty()) {
            System.out.println("-> No hay tareas completadas en la pila.");
            return;
        }
        // Usamos peek() para ver el elemento superior de la estructura LIFO
        Tarea ultima = pilaCompletadas.peek();
        System.out.println("\n-> [ÚLTIMA TAREA COMPLETADA (CIMA DE LA PILA)]:");
        System.out.println(ultima);
    }
}