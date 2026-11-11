package com.example.BehaviouralPattern.CommandPattern;

import java.io.Console;

class TextEditor2{
    public void boldText(){
        System.out.println("Text has been bold");
    }
    public void italicizeText(){
        System.err.println("Text has been italicized.");
    }
    public void underLineText(){
        System.err.println("Text has been underlined.");
    }
    public void changeColor(){
        System.out.println("Color has been changed.");
    }
}
//Command INterface
interface Command{
    void Execute();
}
//Concrete classes for command
class BoldCommand implements Command{
    private TextEditor2 editor;
    public BoldCommand(TextEditor2 editor){
        this.editor = editor;
    }
    @Override 
    public void Execute(){
        editor.boldText();
    }
}
class ChangeColorCommand implements Command{
    private TextEditor2 editor;
    public ChangeColorCommand(TextEditor2 editor){
        this.editor = editor;
    }
    @Override 
    public void Execute(){
        editor.changeColor();
    }
}
class Button{
    private Command command;
    public void SetCommand(Command command){
        this.command = command;
    }
    public void OnClick(){
        command.Execute();
    }
}
public class WithCommandPattern {
    public static void main(String[] args) {
        TextEditor2 editor = new TextEditor2();
        Button button = new Button();
        button.SetCommand(new BoldCommand(editor));
        button.SetCommand(new ChangeColorCommand(editor));
        button.OnClick();
    }
}
