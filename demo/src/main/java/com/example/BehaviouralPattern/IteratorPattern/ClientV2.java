package com.example.BehaviouralPattern.IteratorPattern;

import java.util.Iterator;

public class ClientV2 {
    public static void main(String[] args) {
        BookCollectionV2 bookCollection = new BookCollectionV2();
        bookCollection.addBook(new Book("JavaBook"));
        bookCollection.addBook(new Book("DSABook"));
        bookCollection.addBook(new Book("C#Book"));

        Iterator<Book> iterator = bookCollection.createIterator();
        while(iterator.hasNext()){
            Book book = iterator.next();
            System.out.println("Book Title" + book.GetTile());
        }
    }
}
