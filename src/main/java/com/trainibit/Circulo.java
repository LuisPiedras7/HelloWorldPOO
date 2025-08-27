package com.trainibit;

public class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }
    public String toString(){
        return "Circulo [radio=" + radio + "]";
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }
    @Override
    public Double calcularArea() {
        return 3.1416 * (radio * radio);
    }

}
