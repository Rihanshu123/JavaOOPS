package com.example.BehaviouralPattern.MementoPattern;

public class TextEditorMain {
    public static void main(String[] args) {
        TextEditor textEditor = new TextEditor();
        CareTaker careTaker = new CareTaker();
        textEditor.Write("hello world");
        careTaker.saveState(textEditor);
        textEditor.Write("I am a developer");
        careTaker.saveState(textEditor);
        careTaker.undo(textEditor);
        System.out.println(textEditor.getContent());
    }
}