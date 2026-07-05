package com.library.repository;

import org.springframework.stereotype.Repository;

@Repository
public class BookRepository {

    public BookRepository() {
        System.out.println("BookRepository Object Created");
    }

    public void display() {
        System.out.println("Book Repository Working...");
    }

}
