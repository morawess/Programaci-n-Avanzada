/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patronmemento;
import java.util.Stack;
/**
 *
 * @author PC
 */
public class History {    //este sería caretaker
    private Stack<EditorMemento> states = new Stack<>();

    public void push(EditorMemento state) {
        states.push(state);
    }

    // Se saca el ultimo estado guardado
    public EditorMemento pop() {
        if (states.isEmpty()) {
            return null;
        }
        return states.pop();
    }
}
