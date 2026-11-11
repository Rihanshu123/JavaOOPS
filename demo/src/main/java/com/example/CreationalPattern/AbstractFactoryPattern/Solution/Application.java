package com.example.CreationalPattern.AbstractFactoryPattern.Solution;

//Abstract factory
interface UIFactory{
    Button CreateBUtton();
    ScrollBar CreateScrollBar();
}

//concrete factory
class WindowsFactory implements UIFactory{

    @Override
    public Button CreateBUtton() {
        return new WindowsButton();
    }

    @Override
    public ScrollBar CreateScrollBar() {
        return new WindowsScrollBar();
    }

}
class MacOSFactory implements UIFactory{

    @Override
    public Button CreateBUtton() {
        return new MacOSButton();
    }

    @Override
    public ScrollBar CreateScrollBar() {
        return new MacOSScrollBar();
    }

}
public class Application {
    private Button button;
    private ScrollBar scrollBar;
    public Application(UIFactory factory) {
        this.button = factory.CreateBUtton();
        this.scrollBar = factory.CreateScrollBar();
    }
    public void renderUI(){
        button.render();
        scrollBar.scroll();
    }
    public static void main(String[] args) {
        //Use windows UI
        UIFactory windowsFactory = new WindowsFactory();
        Application app = new Application(new MacOSFactory());
        app.renderUI();
    }
}
