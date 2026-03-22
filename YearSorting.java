package com.library.management;

import java.util.Comparator;

public class YearSorting implements Comparator<Book> {

    @Override
    public int compare(Book b1, Book b2) {
        int y1 = Integer.parseInt(b1.getYear());
        int y2 = Integer.parseInt(b2.getYear());
        return Integer.compare(y1, y2);
    }
}
