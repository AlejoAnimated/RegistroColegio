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
public class PersonaTest {

    @Test
    public void testReporte() {
        Persona persona = new Persona("Danna", "Calle 10", "123456789", "09/09/2006");
        String esperado = "Nombre: Danna | Dirección: Calle 10 | Teléfono: 123456789 | Fecha Nacimiento: 09/09/2006";
        assertEquals(esperado, persona.reporte());
    }
}
