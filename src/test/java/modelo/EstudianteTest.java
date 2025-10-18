/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author efrai
 */
public class EstudianteTest {

    @Test
    public void testReporte() {
        Estudiante estudiante = new Estudiante("María Isabella", "Cra 20", "987654321", "15/05/2017", "3ro");
        String esperado = "- Nombre: María Isabella | Dirección: Cra 20 | Teléfono: 987654321 | Fecha Nacimiento: 15/05/2017 | Grado: 3ro";
        assertEquals(esperado, estudiante.reporte());
    }
}
