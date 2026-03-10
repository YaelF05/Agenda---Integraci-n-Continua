package org.example;

import org.example.agenda.Agenda;
import org.example.agenda.Tarea;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AgendaTest {

    private Agenda agenda;

    @BeforeEach
    void setUp() {
        agenda = new Agenda();
    }

    @Test
    void testAgregarTarea() {
        agenda.agregarTarea("Comprar leche");

        List<Tarea> tareas = agenda.getTareas();

        assertEquals(1, tareas.size(), "Debe haber exactamente una tarea en la lista.");
        assertEquals("Comprar leche", tareas.get(0).getDescripcion(), "La descripción debe coincidir.");
    }

    @Test
    void testAgregarVariasTareas() {
        agenda.agregarTarea("Tarea 1");
        agenda.agregarTarea("Tarea 2");
        agenda.agregarTarea("Tarea 3");

        assertEquals(3, agenda.getTareas().size(), "Deben existir tres tareas en la lista.");
    }

    @Test
    void testMarcarTareaComoCompletada() {
        agenda.agregarTarea("Estudiar Java");
        agenda.marcarComoCompletada(0);

        assertTrue(agenda.getTareas().get(0).isCompletada(), "La tarea debe estar marcada como completada.");
    }

}
