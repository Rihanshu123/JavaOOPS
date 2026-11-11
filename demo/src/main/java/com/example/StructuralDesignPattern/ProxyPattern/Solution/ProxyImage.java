package com.example.StructuralDesignPattern.ProxyPattern.Solution;

public class ProxyImage implements Image{
    private String fileName;
    //proxy reference to real image.
    private RealImage realImage;
    public ProxyImage(String fileName) {
        this.fileName =  fileName;
    }
    @Override 
    public void display(){
        if(realImage == null){
            realImage = new RealImage(fileName); //Image is loaded + cached
        }
        realImage.display();
    }
}
