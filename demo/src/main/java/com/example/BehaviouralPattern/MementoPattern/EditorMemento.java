package com.example.BehaviouralPattern.MementoPattern;

//Mementor class
public class EditorMemento {
    private final String Content;
    public EditorMemento(String content) {
        this.Content = content;
    }
    public String GetContent(){
        return Content;
    }
}
