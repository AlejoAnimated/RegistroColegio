/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author efrai
 */
public class Estudiante extends Persona {

    private String grado;

    public Estudiante(String nombre, String direccion, String telefono, String fechaNacimiento, String grado) {
        super(nombre, direccion, telefono, fechaNacimiento);
        this.grado = grado;
    }

    @Override
    public String reporte() {
        
        return "- " + super.reporte() + " | Grado: " + grado;
    }
}
