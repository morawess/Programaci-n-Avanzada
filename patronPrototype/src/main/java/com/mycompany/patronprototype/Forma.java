/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patronprototype;

/**
 *
 * @author PC
 */
public abstract class Forma {
    private String color;

    public Forma(String color) {
        this.color = color;
    }
    
    //constructor de copia
    public Forma(Forma formaTarget) {
        if (formaTarget != null) {
            this.color = formaTarget.color;
        }
    }
    //método que las subclases van a implemenatar
    public abstract Forma clonar();

    //getters y setters
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
