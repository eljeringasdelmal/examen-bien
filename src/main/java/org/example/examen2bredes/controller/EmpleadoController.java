package org.example.examen2bredes.controller;

import org.example.examen2bredes.model.*;

public class EmpleadoController {

    public double procesar(String tipo, String nombre, double salarioBase, int antiguedad,
                           int horas, double pagoHora, double ventas) {

        if (tipo == null || nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("Datos inválidos");
        }

        if (salarioBase < 0 || antiguedad < 0 || horas < 0 || pagoHora < 0 || ventas < 0) {
            throw new IllegalArgumentException("Valores negativos no permitidos");
        }

        Empleado emp;

        switch (tipo.toLowerCase()) {
            case "fijo":
                emp = new EmpleadoFijo(nombre, salarioBase, antiguedad);
                break;

            case "horas":
                emp = new EmpleadoPorHoras(nombre, salarioBase, antiguedad, horas, pagoHora);
                break;

            case "comision":
                emp = new EmpleadoComisionista(nombre, salarioBase, antiguedad, ventas);
                break;

            default:
                throw new IllegalArgumentException("Tipo no válido. Usa: fijo, horas o comision");
        }

        return emp.calcularSalario();
    }
}