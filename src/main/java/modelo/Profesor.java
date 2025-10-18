/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author efrai
 */
public class Profesor extends Persona {

    
    private String cedula;
    private String area;
    private double salarioHora;
    private int horasDictadas;
    private double pagoMensual; // almacena el pago final
    private double prestaciones;

    public Profesor(String nombre, String direccion, String telefono, String fechaNacimiento,
            String cedula, String area, double salarioHora, int horasDictadas) {
        super(nombre, direccion, telefono, fechaNacimiento);
        this.cedula = cedula;
        this.area = area;
        this.salarioHora = salarioHora;
        this.horasDictadas = horasDictadas;
        this.pagoMensual = 0;
        this.prestaciones = 0;
    }

    public double calcularPagoMensual() {
        double pago = salarioHora * horasDictadas;
        pago += pago * 0.20; // 20% por preparación
        this.pagoMensual = pago;
        this.prestaciones = pago * 0.17;
        return pago;
    }

    public double calcularPagoMensual(int horasExtra) {
        int totalHoras = horasDictadas + horasExtra;
        double pago = salarioHora * totalHoras;
        pago += pago * 0.20;
        this.pagoMensual = pago;
        this.prestaciones = pago * 0.17;
        return pago;
    }

    public double getPagoMensual() {
        return pagoMensual;
    }

    public double getPrestaciones() {
        return prestaciones;
    }

    @Override
    public String reporte() {
        return "- " + super.reporte()+ " | Cédula: " + cedula + " | Área: " + area + " | Pago Mensual: $" + pagoMensual + " | Prestaciones: $" + prestaciones;
    }
}
