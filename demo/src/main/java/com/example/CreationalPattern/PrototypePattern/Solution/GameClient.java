package com.example.CreationalPattern.PrototypePattern.Solution;

public class GameClient {
    public static void main(String[] args) {
        GameBoard gameBoard= new GameBoard();
        gameBoard.addPiece(new GamePiece("Red", 1));
        gameBoard.addPiece(new GamePiece("Blue", 2));
        gameBoard.showBoardState();

        //checkpoint this state

        GameBoard copiedBoard = gameBoard.clone();
        System.out.println("Copied Board");
        copiedBoard.showBoardState();
    }
}
