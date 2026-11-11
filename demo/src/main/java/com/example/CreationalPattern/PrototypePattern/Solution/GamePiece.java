package com.example.CreationalPattern.PrototypePattern.Solution;

public class GamePiece implements Prototype<GamePiece>{
    private String color;
    private int position;
    public GamePiece(String color, int position){
        this.color = color;
        this.position = position;
    }
    public void SetColor(String color){
        this.color = color;
    }
    public void SetPosition(int position){
        this.position = position;
    }
    public String getColor(){
        return this.color;
    }
    public int getPosition(){
        return position;
    }
    @Override 
    public String toString(){
        return "GamePiece{" +
        "colors" + color + '\'' +
        "position" + position + '}';
    }
    @Override 
    public GamePiece clone(){
        return new GamePiece(color, position);
    }
}
