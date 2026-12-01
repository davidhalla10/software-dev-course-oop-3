package org.example;

public class Movie extends LibraryItem {
    private int durationMinutes;

    public Movie(String title, String author, int year, int durationMinutes) {
        super(title, author, year);
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    @Override
    public String toString() {
        return super.toString() + ", Duration: " + durationMinutes + " minutes";
    }
}
