/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patronprototype;

/**
 *
 * @author PC
 */
public class Circulo extends Forma{
    private int radio;

    public Circulo(String color, int radio) {
        super(color);
        this.radio = radio;
    }

    public Circulo(Circulo circuloTarget) {
        super(circuloTarget); // copia el estado de la clase padre
        if (circuloTarget != null) {
            this.radio = circuloTarget.radio;
        }
    }

    @Override
    public Forma clonar() {
        return new Circulo(this);
    }

    @Override
    public String toString() {
        return "Circulo{color= " + getColor() + ", radio=" + radio + '}';
    }
    
    
}
