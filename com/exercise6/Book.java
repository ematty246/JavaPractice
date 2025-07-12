package com.exercise6;

class Book {
    int bookId;
    String title;
    String author;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }

    public void printBook() {
        System.out.println("Book ID: " + bookId + ", Title: \"" + title + "\", Author: " + author);
    }
}
