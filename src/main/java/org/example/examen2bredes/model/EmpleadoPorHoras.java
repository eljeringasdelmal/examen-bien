package org.example.examen2bredes.model;

public class EmpleadoPorHoras extends Empleado {

    private int horas;
    private double pagoHora;

    public EmpleadoPorHoras(String nombre, double salarioBase, int antiguedad, int horas, double pagoHora) {
        super(nombre, salarioBase, antiguedad);
        this.horas = horas;
        this.pagoHora = pagoHora;
    }

    @Override
    public double calcularSalario() {
        double salario;

        if (horas > 40) {
            int extras = horas - 40;
            salario = (40 * pagoHora) + (extras * pagoHora * 2);
        } else {
            salario = horas * pagoHora;
        }

        if (horas < 10) {
            salario *= 0.95;
        }

        return aplicarSalarioMinimo(salario);
    }
}