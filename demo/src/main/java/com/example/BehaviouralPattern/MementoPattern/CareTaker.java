package com.example.BehaviouralPattern.MementoPattern;

import java.util.Stack;

//CareTaker class : Manage mementos(snapshot of the textEditor state)
public class CareTaker {
    private final Stack<EditorMemento> history = new Stack<>();
    public void saveState(TextEditor editor){
        history.push(editor.Save());
    }
    public void undo(TextEditor editor){
        if(!history.isEmpty()){
            history.pop();
            editor.restore(history.peek());
        }
    }
}
