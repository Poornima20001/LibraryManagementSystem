package com.library.management;

import java.util.*;

public class LibraryManagementSystem {

    public static void main(String[] args) {

        List<Book> bookList = new ArrayList<>();

        // Add books
        bookList.add(new Book(1, "Head First Java", "Kathy Sierra", "Java", "2005"));
        bookList.add(new Book(1, "Head First Java", "Kathy Sierra", "Java", "2005"));
        bookList.add(new Book(2, "Effective Java", "Joshua Bloch", "Java", "2018"));
        bookList.add(new Book(3, "Java Beginner Guide", "Herbert Schildt", "Java", "2018"));

        bookList.add(new Book(10, "Inception", "Christopher Nolan", "Movie", "2010"));
        bookList.add(new Book(10, "Inception", "Christopher Nolan", "Movie", "2010"));

        bookList.add(new Book(20, "Pride and Prejudice", "Jane Austen", "Novel", "1813"));
        bookList.add(new Book(21, "The Hobbit", "Tolkien", "Novel", "1937"));

        // Display all
        System.out.println("ALL BOOKS:");
        bookList.forEach(System.out::println);

        // Unique books
        System.out.println("\nUNIQUE BOOKS:");
        Set<Book> uniqueBooks = new HashSet<>(bookList);
        uniqueBooks.forEach(System.out::println);

        // Sort by ID
        System.out.println("\nSORT BY ID:");
        bookList.sort(new IdSorting());
        bookList.forEach(System.out::println);

        // Sort by Title
        System.out.println("\nSORT BY TITLE:");
        bookList.sort(new TitleSorting());
        bookList.forEach(System.out::println);

        // Sort by Year
        System.out.println("\nSORT BY YEAR:");
        bookList.sort(new YearSorting());
        bookList.forEach(System.out::println);
    }
}
