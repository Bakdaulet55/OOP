package com.library;

public class Loan {
    private String bookTitle;
    private int daysElapsed;
    private double dailyFee;
    private boolean returned;

    public Loan() {
        this.bookTitle = "Untitled";
        this.daysElapsed = 0;
        this.dailyFee = 1.5;
        this.returned = false;
    }

    public Loan(String bookTitle, int daysElapsed, double dailyFee, boolean returned) {
        this.bookTitle = bookTitle;
        setDaysElapsed(daysElapsed);
        setDailyFee(dailyFee);
        this.returned = returned;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        if (bookTitle != null && !bookTitle.trim().isEmpty()) {
            this.bookTitle = bookTitle.trim();
        }
    }

    public int getDaysElapsed() {
        return daysElapsed;
    }

    public void setDaysElapsed(int daysElapsed) {
        if (daysElapsed >= 0) {
            this.daysElapsed = daysElapsed;
        }
    }

    public double getDailyFee() {
        return dailyFee;
    }

    public void setDailyFee(double dailyFee) {
        if (dailyFee >= 0.0) {
            this.dailyFee = dailyFee;
        }
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    public double calculatePenalty(int allowedDays) {
        if (this.returned || this.daysElapsed <= allowedDays) {
            return 0.0;
        }
        return (this.daysElapsed - allowedDays) * this.dailyFee;
    }

    public void advanceDays(int days) {
        if (days > 0 && !this.returned) {
            this.daysElapsed += days;
        }
    }

    public void markReturned() {
        this.returned = true;
    }
}
