package com.trainibit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List <Figura> figuras = new ArrayList<>();
        Circulo circulo = new Circulo(5);
        Cuadrado cuadrado = new Cuadrado(8);
        figuras.add(circulo);
        figuras.add(cuadrado);
        for (Figura figura : figuras) {
            System.out.println(figura);
        }
        Collections.shuffle(figuras);
        for (Figura figura : figuras) {
            double area = figura.calcularArea();
            System.out.println(figura + " area: " + area);
        }
    }
}