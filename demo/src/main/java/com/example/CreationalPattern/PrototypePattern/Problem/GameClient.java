package com.example.CreationalPattern.PrototypePattern.Problem;

public class GameClient {
    public static void main(String[] args) {
        GameBoard gameBoard= new GameBoard();
        gameBoard.addPiece(new GamePiece("Red", 1));
        gameBoard.addPiece(new GamePiece("Blue", 2));
        gameBoard.showBoardState();

        //now if we need checkpoint for state

        GameBoard copiedBoard = new GameBoard();
        for(GamePiece piece : gameBoard.getPieces()){
            copiedBoard.addPiece(new GamePiece(piece.getColor(), piece.getPosition()));
        }

        System.out.println("Copied board");
        copiedBoard.getPieces();
        copiedBoard.showBoardState(); 
    }
}
