package com.library;

public class Book {
    private static int totalBooksCreated = 0;

    private String title;
    private int pages;
    private double rating;
    private boolean available;

    public Book() {
        this.title = "Untitled";
        this.pages = 1;
        this.rating = 0.0;
        this.available = true;
        totalBooksCreated++;
    }

    public Book(String title, int pages, double rating, boolean available) {
        setTitle(title);
        setPages(pages);
        setRating(rating);
        this.available = available;
        totalBooksCreated++;
    }

    public static int getTotalBooksCreated() {
        return totalBooksCreated;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title.trim();
        } else {
            this.title = "Untitled";
        }
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        } else {
            System.out.println("Invalid pages value for '" + this.title + "', keeping " + this.pages);
        }
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        if (rating >= 0.0 && rating <= 5.0) {
            this.rating = rating;
        } else {
            System.out.println("Rating must be between 0.0 and 5.0");
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int estimateReadingDays(int pagesPerDay) {
        if (pagesPerDay <= 0) {
            return -1;
        }
        return (int) Math.ceil((double) this.pages / pagesPerDay);
    }

    public boolean borrowBook() {
        if (!this.available) {
            return false;
        }
        this.available = false;
        return true;
    }

    public void returnBook() {
        this.available = true;
    }
}
