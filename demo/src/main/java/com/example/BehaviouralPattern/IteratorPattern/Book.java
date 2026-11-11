package com.example.BehaviouralPattern.IteratorPattern;

public class Book{
    private String title;
    public Book(String title){
        this.title = title;
    }
    public String GetTile(){
        return title;
    }
    @Override
    public String toString() {
        return title;
    }
}