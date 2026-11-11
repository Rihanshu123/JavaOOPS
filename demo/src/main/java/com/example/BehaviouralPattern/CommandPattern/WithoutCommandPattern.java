package com.example.BehaviouralPattern.CommandPattern;

class TextEditor{
    public void boldText(){
        System.out.println("Text has been bold");
    }
    public void italicizeText(){
        System.err.println("Text has been italicized.");
    }
    public void underLineText(){
        System.err.println("Text has been underlined");
    }
}
class BoldButton{
    public TextEditor editor;
    public BoldButton(TextEditor editor) {
        this.editor = editor;
    }
    public void click(){
        editor.boldText();
    }
}
class ItalicButton{
    public TextEditor editor;
    public ItalicButton(TextEditor editor) {
        this.editor = editor;
    }
    public void click(){
        editor.italicizeText();
    }
}
public class WithoutCommandPattern {
public static void main(String[] args) {
    TextEditor editor = new TextEditor();
    BoldButton button = new BoldButton(editor);
    //Here things are tightly coupoled.
    button.click();
}
}
