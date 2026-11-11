package com.example.BehaviouralPattern.IteratorPattern;

public class ClientV1 {
    public static void main(String[] args) {
        BookCollection bookCollection = new BookCollection();
        bookCollection.addBook(new Book("JavaBook"));
        bookCollection.addBook(new Book("DSABook"));
        bookCollection.addBook(new Book("C#Book"));

        for(int i=0;i<bookCollection.GetBooks().size();i++){
            System.out.println(bookCollection.GetBooks().get(i));
        }
    }
}
