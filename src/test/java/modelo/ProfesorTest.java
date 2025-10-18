/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

/**
 *
 * @author efrai
 */
public class ProfesorTest {

    private Profesor profesor;

    @BeforeEach
    public void setUp() {
        profesor = new Profesor("Carlos", "Av. 3", "301223344", "01/01/1980", "12345", "Matemáticas", 50000, 20);
    }

    @Test
    public void testCalcularPagoMensual() {
        double pago = profesor.calcularPagoMensual();
        assertEquals(1200000, pago, 0.001);
        assertEquals(204000, profesor.getPrestaciones(), 0.001);
    }

    @Test
    public void testCalcularPagoMensualConHorasExtra() {
        double pago = profesor.calcularPagoMensual(5);
        assertEquals(1500000, pago, 0.001);
        assertEquals(255000, profesor.getPrestaciones(), 0.001);
    }

    @Test
    public void testReporte() {
        profesor.calcularPagoMensual();
        String esperado = "- Nombre: Carlos | Dirección: Av. 3 | Teléfono: 301223344 | Fecha Nacimiento: 01/01/1980 | Cédula: 12345 | Área: Matemáticas | Pago Mensual: $1200000.0 | Prestaciones: $204000.00000000003";
        assertEquals(esperado, profesor.reporte());
    }
}
