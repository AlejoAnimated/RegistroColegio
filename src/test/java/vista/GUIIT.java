/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package vista;

import modelo.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

/**
 *
 * @author efrai
 */
public class GUIIT {
    
    private GUI gui;
    private ArrayList<Estudiante> estudiantes;
    private ArrayList<Profesor> profesores;

    private Estudiante estudiante1, estudiante2;
    private Profesor profesor1, profesor2, profesor3;

    @BeforeEach
    void beforeEach() {
        gui = new GUI();

        estudiantes = new ArrayList<>();
        profesores = new ArrayList<>();

        // Estudiantes base
        estudiante1 = new Estudiante("Mario", "Calle 1", "301", "01/01/2010", "10A");
        estudiante2 = new Estudiante("Julia", "Calle 2", "302", "01/02/2010", "10B");

        // Profesores base
        profesor1 = new Profesor("Luis", "Calle A", "300", "02/02/1980", "100", "Arte", 40000, 10);
        profesor2 = new Profesor("Pedro", "Calle B", "301", "03/03/1985", "200", "Historia", 50000, 10);
        profesor3 = new Profesor("Ana", "Calle C", "302", "04/04/1982", "300", "Ciencias", 30000, 10);

        profesor1.calcularPagoMensual();
        profesor2.calcularPagoMensual();
        profesor3.calcularPagoMensual();
    }

    @Test
    public void testRegistrarYListarEstudiantes() {
        estudiantes.add(estudiante1);
        estudiantes.add(estudiante2);

        assertEquals(2, estudiantes.size());
        assertEquals("Julia", estudiante2.reporte().contains("Julia") ? "Julia" : null);
        assertEquals("- Nombre: Julia | Dirección: Calle 2 | Teléfono: 302 | Fecha Nacimiento: 01/02/2010 | Grado: 10B", estudiante2.reporte()
        );
    }

    @Test
    public void testOrdenarProfesoresPorPagoBurbuja() {
        profesores.add(profesor1);
        profesores.add(profesor2);
        profesores.add(profesor3);

        for (int i = 0; i < profesores.size() - 1; i++) {
            for (int j = 0; j < profesores.size() - i - 1; j++) {
                if (profesores.get(j).getPagoMensual() > profesores.get(j + 1).getPagoMensual()) {
                    Profesor cambio = profesores.get(j);
                    profesores.set(j, profesores.get(j + 1));
                    profesores.set(j + 1, cambio);
                }
            }
        }

        assertEquals("Ana", profesores.get(0).nombre); 
        assertEquals("Pedro", profesores.get(2).nombre); 
    }
}