/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patronmemento;

/**
 *
 * @author PC
 */
public class Editor {
    private String content = "";

    public void write(String text) {
        this.content += text;
    }

    public String getContent() {
        return content;
    }

    public EditorMemento save() {
        System.out.println("Guardando estado actual: " + content);
        return new EditorMemento(content);
    }

    public void restore(EditorMemento memento) {
        if (memento != null) {
            this.content = memento.getContent();
            System.out.println("Estado restaurado a: " + content);
        } else {
            System.out.println("No hay estados para restaurar.");
        }
    }
}
