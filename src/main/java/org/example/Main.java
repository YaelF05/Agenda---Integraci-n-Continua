package org.example;

import org.example.agenda.Agenda;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Agenda agenda = new Agenda();
        Scanner scanner = new Scanner(System.in);

        int opcion;
        do {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Opción inválida. Seleccione una opción: ");
                scanner.next();
            }
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Descripción de la nueva tarea: ");
                    String desc = scanner.nextLine();
                    agenda.agregarTarea(desc);
                    System.out.println("Tarea agregada correctamente.\n");
                }
                case 2 -> {
                    System.out.println("\nLista de tareas");
                    agenda.listarTareas();
                    System.out.println();
                }
                case 3 -> {
                    System.out.println("\nMarcar tarea como completada");
                    agenda.listarTareas();
                    System.out.print("Número de tarea a completar: ");
                    while (!scanner.hasNextInt()) {
                        System.out.print("Número inválido. Intente de nuevo: ");
                        scanner.next();
                    }
                    int idx = scanner.nextInt() - 1;
                    scanner.nextLine();
                    try {
                        agenda.marcarComoCompletada(idx);
                        System.out.println("Tarea marcada como completada.\n");
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("Número de tarea inválido.\n");
                    }
                }
                case 4 -> {
                    System.out.println("\nEliminar una tarea");
                    agenda.listarTareas();
                    System.out.print("Número de tarea a eliminar: ");
                    while (!scanner.hasNextInt()) {
                        System.out.print("Número inválido. Intente de nuevo: ");
                        scanner.next();
                    }
                    int idx = scanner.nextInt() - 1;
                    scanner.nextLine();
                    try {
                        agenda.eliminarTarea(idx);
                        System.out.println("Tarea eliminada correctamente.\n");
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("Número de tarea inválido.\n");
                    }
                }
                case 5 -> System.out.println("\nAdios");
                default -> System.out.println(" Opción no válida. Intente de nuevo.\n");
            }
        } while (opcion != 6);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("ORGANIZADOR DE TAREAS");
        System.out.println("1. Agregar una nueva tarea");
        System.out.println("2. Listar todas las tareas");
        System.out.println("3. Marcar tarea como completada");
        System.out.println("4. Eliminar una tarea");
        System.out.println("5. Ejecutar auto-diagnóstico (Tests)");
        System.out.println("6. Salir");
    }
}