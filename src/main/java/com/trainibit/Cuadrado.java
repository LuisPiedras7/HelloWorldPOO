package com.trainibit;

public class Cuadrado extends Figura {
    private double lado;

    public Cuadrado(double lado) {
        this.lado = lado;
    }

    public String toString() {
        return "Cuadrado{" + "lado=" + lado + '}';
    }
    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }
    @Override
    public Double calcularArea() {
        return lado * lado;
    }
}
