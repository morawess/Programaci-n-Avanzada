/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patronprototype;

/**
 *
 * @author PC
 */
public class Rectangulo extends Forma {
    private int ancho;
    private int alto;

    public Rectangulo(String color, int ancho, int alto) {
        super(color);
        this.ancho = ancho;
        this.alto = alto;
    }

    public Rectangulo(Rectangulo rectanguloTarget) {
        super(rectanguloTarget);
        if (rectanguloTarget != null) {
            this.ancho = rectanguloTarget.ancho;
            this.alto = rectanguloTarget.alto;
        }
    }

    @Override
    public Forma clonar() {
        return new Rectangulo(this);
    }

    @Override
    public String toString() {
        return "Rectángulo {color=" + getColor() + ", ancho=" + ancho + ", alto=" + alto + "}";
    }
}
