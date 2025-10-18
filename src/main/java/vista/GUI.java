/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import modelo.Estudiante;
import modelo.Profesor;

/**
 *
 * @author efrai
 */
public class GUI {

    private ArrayList<Estudiante> estudiantes = new ArrayList<>();
    private ArrayList<Profesor> profesores = new ArrayList<>();

    public void menu() {
        int opcion;

        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "REGISTRO COLEGIO: \n\n"
                    + "1. Registrar Estudiante\n"
                    + "2. Registrar Profesor\n"
                    + "3. Mostrar Estudiantes\n"
                    + "4. Mostrar Profesores (ordenados por salario)\n"
                    + "5. Salir\n\n"
                    + "Seleccione una opción:"));

            switch (opcion) {
                case 1:
                    registrarEstudiante();
                    break;
                case 2:
                    registrarProfesor();
                    break;
                case 3:
                    mostrarEstudiantes();
                    break;
                case 4:
                    mostrarProfesores();
                    break;
                case 5:
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida");
            }

        } while (opcion != 5);
    }

    private void registrarEstudiante() {
        String nombre = JOptionPane.showInputDialog("Nombre:");
        String direccion = JOptionPane.showInputDialog("Dirección:");
        String telefono = JOptionPane.showInputDialog("Teléfono:");
        String fecha = JOptionPane.showInputDialog("Fecha de nacimiento (DD/MM/AAAA):");
        String grado = JOptionPane.showInputDialog("Grado:");

        estudiantes.add(new Estudiante(nombre, direccion, telefono, fecha, grado));
        JOptionPane.showMessageDialog(null, "Estudiante registrado correctamente.");
    }

    private void registrarProfesor() {
        String nombre = JOptionPane.showInputDialog("Nombre:");
        String direccion = JOptionPane.showInputDialog("Dirección:");
        String telefono = JOptionPane.showInputDialog("Teléfono:");
        String fecha = JOptionPane.showInputDialog("Fecha de nacimiento (DD/MM/AAAA):");
        String cedula = JOptionPane.showInputDialog("Cédula:");
        String area = JOptionPane.showInputDialog("Área de trabajo:");
        double salarioHora = Double.parseDouble(JOptionPane.showInputDialog("Salario por hora:"));
        int horasDictadas = Integer.parseInt(JOptionPane.showInputDialog("Horas dictadas este mes:"));

        Profesor profesor = new Profesor(nombre, direccion, telefono, fecha, cedula, area, salarioHora, horasDictadas);

        int opcion = Integer.parseInt(JOptionPane.showInputDialog("¿El profesor tiene horas extra?\n1. Sí\n2. No"));

        if (opcion == 1) {
            int horasExtra = Integer.parseInt(JOptionPane.showInputDialog("¿Cuántas horas extra?"));
            profesor.calcularPagoMensual(horasExtra);
        } else {
            profesor.calcularPagoMensual();
        }

        profesores.add(profesor);
        JOptionPane.showMessageDialog(null, "Profesor registrado correctamente.\nPago calculado: $" + profesor.getPagoMensual());
    }

    private void mostrarEstudiantes() {
        if (estudiantes.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay estudiantes registrados.");
            return;
        }

        String texto = "LISTA DE ESTUDIANTES \n\n";
        for (Estudiante estudiantes : estudiantes) {
            texto += estudiantes.reporte() + "\n";
        }
        JOptionPane.showMessageDialog(null, texto);
    }

    private void mostrarProfesores() {
        if (profesores.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay profesores registrados.");
            return;
        }

        for (int i = 0; i < profesores.size() - 1; i++) {
            for (int j = 0; j < profesores.size() - i - 1; j++) {
                if (profesores.get(j).getPagoMensual() > profesores.get(j + 1).getPagoMensual()) {
                    Profesor cambio = profesores.get(j);
                    profesores.set(j, profesores.get(j + 1));
                    profesores.set(j + 1, cambio);
                }
            }
        }

        String texto = "LISTA DE PROFESORES (Salario menor a mayor) \n\n";
        double totalPrestaciones = 0;

        for (Profesor profesores : profesores) {
            texto += profesores.reporte() + "\n";
            totalPrestaciones += profesores.getPrestaciones();
        }

        texto += "\nTOTAL PRESTACIONES SOCIALES A PAGAR: $" + totalPrestaciones;
        JOptionPane.showMessageDialog(null, texto);
    }
}
