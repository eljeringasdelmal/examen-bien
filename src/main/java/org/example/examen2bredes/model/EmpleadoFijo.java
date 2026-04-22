package org.example.examen2bredes.model;

public class EmpleadoFijo extends Empleado {

    public EmpleadoFijo(String nombre, double salarioBase, int antiguedad) {
        super(nombre, salarioBase, antiguedad);
    }

    @Override
    public double calcularSalario() {
        double salario = getSalarioBase();

        if (getAntiguedad() > 10) {
            salario *= 1.20;
        } else if (getAntiguedad() > 5) {
            salario *= 1.10;
        }

        return aplicarSalarioMinimo(salario);
    }
}