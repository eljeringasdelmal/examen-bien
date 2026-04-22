package org.example.examen2bredes.model;

public class EmpleadoComisionista extends Empleado {

    private double ventas;

    public EmpleadoComisionista(String nombre, double salarioBase, int antiguedad, double ventas) {
        super(nombre, salarioBase, antiguedad);
        this.ventas = ventas;
    }

    @Override
    public double calcularSalario() {
        double salario = ventas * 0.10;

        if (ventas > 10000) {
            salario += ventas * 0.05;
        }

        return aplicarSalarioMinimo(salario);
    }
}