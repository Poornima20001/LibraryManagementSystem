package com.library.management;

import java.util.Comparator;

public class IdSorting implements Comparator<Book> {

    @Override
    public int compare(Book b1, Book b2) {
        return b1.getId() - b2.getId();
    }
}
