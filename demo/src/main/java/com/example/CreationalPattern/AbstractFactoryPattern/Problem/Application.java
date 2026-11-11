package com.example.CreationalPattern.AbstractFactoryPattern.Problem;
//Windows UI component
class WindowsButton{
    public void render(){
        System.out.println("Rendering windows button");
    }
} 
class WindowsScrollBar{
    public void render(){
        System.out.println("Rendering windows scroll bar");
    }
}
class MacScrollBar{
    public void render(){
        System.out.println("Rendering mac scroll bar");
    }
}
class MacButton{
    public void render(){
        System.out.println("Rendering mac button");
    }
} 
public class Application {
    public static void main(String[] args) {
        //Windows UI
        WindowsButton button = new WindowsButton();
        WindowsScrollBar scrollBar = new WindowsScrollBar();
        button.render();
        scrollBar.render();
        //1 problem is tight coupling with above concrete classes.
        //2 there is a logical flaw possibility that user can render windows scrollbar with mac button
        //3 hard to extend
    }
}
