/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author efrai
 */
public class Persona {

    public String nombre;
    private String direccion;
    private String telefono;
    private String fechaNacimiento;

    public Persona(String nombre, String direccion, String telefono, String fechaNacimiento) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String reporte() {
        
        return "Nombre: " + nombre + " | Dirección: " + direccion + " | Teléfono: " + telefono+ " | Fecha Nacimiento: " + fechaNacimiento;
    }
}
