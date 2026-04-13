/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.patronprototype;

/**
 *
 * @author PC
 */
public class PatronPrototype {

    public static void main(String[] args) {
        
        Circulo circuloOriginal = new Circulo("Rojo", 10);
        Rectangulo rectanguloOriginal = new Rectangulo("Azul", 20, 30);

        Forma circuloClonado = circuloOriginal.clonar();
        Forma rectanguloClonado = rectanguloOriginal.clonar();

        circuloClonado.setColor("Verde");
        
        System.out.println(" Objetos Originales ");
        System.out.println(circuloOriginal);
        System.out.println(rectanguloOriginal);

        System.out.println("\n Objetos Clonados");
        System.out.println(circuloClonado.toString()); 
        System.out.println(rectanguloClonado.toString());
        
        System.out.println("\nEs el clon el mismo objeto en memoria que el original?");
        System.out.println("Circulo original == Circulo clonado: " + (circuloOriginal == circuloClonado));
        
    }
}
