package com.example.BehaviouralPattern.MementoPattern;

public class TextEditor {
    private String msg;
    public void Write(String content){
        this.msg =  content;
    }
    public String getContent(){
        return msg;
    }
    //Save the current state of editor and give a memento
    public EditorMemento Save(){
        return new EditorMemento(msg);
    }
    //Restore (Memento -> update the state of current content)
    public void restore(EditorMemento memento){
        msg = memento.GetContent();
    }
}
