package org.example.examen2bredes.model;

public abstract class Empleado {

    private String nombre;
    private double salarioBase;
    protected int antiguedad;

    public Empleado(String nombre, double salarioBase, int antiguedad) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
        this.antiguedad = antiguedad;
    }

    public abstract double calcularSalario();

    protected double aplicarSalarioMinimo(double salario) {
        return (salario < 1000) ? 1000 : salario;
    }

    public String getNombre() { return nombre; }
    public double getSalarioBase() { return salarioBase; }
    public int getAntiguedad() { return antiguedad; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }
    public void setAntiguedad(int antiguedad) { this.antiguedad = antiguedad; }
}