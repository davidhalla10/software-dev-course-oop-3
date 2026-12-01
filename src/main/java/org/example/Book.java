package org.example;

import org.w3c.dom.ls.LSOutput;

public class Book extends LibraryItem{
    private int pageCount;

    public Book(String title, String author, int year, int pageCount) {
        super(title, author, year);
        this.pageCount = pageCount;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void readBook() {
        System.out.println("Reading book: " + getTitle());
    }

    @Override
    public String toString() {
        return super.toString() + ", Page Count: " + pageCount;
    }
}
