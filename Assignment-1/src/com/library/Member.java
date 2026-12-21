
package com.library;

public class Member {
    private String fullName;
    private int borrowedCount;
    private double fineBalance;
    private boolean active;

    public Member() {
        this.fullName = "Guest";
        this.borrowedCount = 0;
        this.fineBalance = 0.0;
        this.active = true;
    }

    public Member(String fullName, int borrowedCount, double fineBalance, boolean active) {
        setFullName(fullName);
        setBorrowedCount(borrowedCount);
        setFineBalance(fineBalance);
        this.active = active;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName != null && !fullName.trim().isEmpty()) {
            this.fullName = fullName.trim();
        } else {
            this.fullName = "Guest";
        }
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public void setBorrowedCount(int borrowedCount) {
        if (borrowedCount >= 0) {
            this.borrowedCount = borrowedCount;
        }
    }

    public double getFineBalance() {
        return fineBalance;
    }

    public void setFineBalance(double fineBalance) {
        if (fineBalance >= 0.0) {
            this.fineBalance = fineBalance;
        }
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean canBorrowMore(int maxBooks) {
        return this.active && this.borrowedCount < maxBooks && this.fineBalance == 0.0;
    }

    public void addFine(double amount) {
        if (amount > 0.0) {
            this.fineBalance += amount;
        }
    }

    public void payFine(double amount) {
        if (amount > 0.0) {
            this.fineBalance = Math.max(0.0, this.fineBalance - amount);
        }
    }
}
