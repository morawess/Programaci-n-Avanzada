/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.patronmemento;

/**
 *
 * @author PC
 */
public class PatronMemento {

    public static void main(String[] args) {
        Editor editor = new Editor();
        History history = new History();

        editor.write("hola. ");
        history.push(editor.save()); // guarda "hola,"

        editor.write("Este es el patron Memento. ");
        history.push(editor.save()); // guarda: "hola. Este es el patrón Memento. "

        // 3. Nos equivocamos escribiendo
        editor.write("Esto es un error");
        System.out.println("Texto actual con error: " + editor.getContent());

        System.out.println("Ctrl+Z");
        
        // se restaura al estado anteriror
        editor.restore(history.pop()); 

        System.out.println("Ctrl+Z otra vez");
        
        // se restaura al anterior. 
        editor.restore(history.pop());
    }
}
