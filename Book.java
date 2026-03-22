package com.library.management;

import java.util.Objects;

public class Book {

    private int id;
    private String title;
    private String author;
    private String category;
    private String year;

    public Book(int id, String title, String author, String category, String year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.year = year;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public String getYear() { return year; }

    @Override
    public String toString() {
        return "Book [id=" + id + ", title=" + title + ", author=" + author +
                ", category=" + category + ", year=" + year + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Book)) return false;
        Book b = (Book) obj;
        return this.id == b.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
