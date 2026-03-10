package org.example.agenda;

import java.util.ArrayList;
import java.util.List;

public class Agenda {

    private final List<Tarea> tareas;

    public Agenda() {
        this.tareas = new ArrayList<>();
    }

    public void agregarTarea(String descripcion) {
        tareas.add(new Tarea(descripcion));
    }

    public void marcarComoCompletada(int indice) {
        tareas.get(indice).setCompletada(true);
    }

    public void eliminarTarea(int indice) {
        tareas.remove(indice);
    }

    public List<Tarea> getTareas() {
        return tareas;
    }

    public void listarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas.");
            return;
        }
        for (int i = 0; i < tareas.size(); i++) {
            System.out.println((i + 1) + ". " + tareas.get(i));
        }
    }
}
