package com.library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // No-arg and parameterized constructors
        Book defaultBook = new Book();
        Book cleanCode = new Book("Clean Code", 464, 4.8, true);

        System.out.print("Enter book title: ");
        String inputTitle = scanner.nextLine();
        System.out.print("Enter pages count: ");
        int inputPages = scanner.nextInt();
        scanner.nextLine();

        Book customBook = new Book();
        customBook.setTitle(inputTitle);
        customBook.setPages(inputPages);
        customBook.setRating(4.5);

        // Before / after state via getters & setters
        System.out.println("Before update: " + defaultBook.getTitle() + ", pages=" + defaultBook.getPages());
        defaultBook.setTitle("Effective Java");
        defaultBook.setPages(416);
        defaultBook.setRating(4.9);
        System.out.println("After update:  " + defaultBook.getTitle() + ", pages=" + defaultBook.getPages());

        // Non-static methods on Book
        System.out.println("Reading days for Clean Code (40/day): " + cleanCode.estimateReadingDays(40));
        System.out.println("Borrowed Clean Code: " + cleanCode.borrowBook());
        System.out.println("Available after borrow: " + cleanCode.isAvailable());
        cleanCode.returnBook();

        // Array of >= 3 objects of the same class + loop
        Book[] catalog = {defaultBook, cleanCode, customBook};
        System.out.println("\n--- Catalog ---");
        for (Book b : catalog) {
            System.out.println(b.getTitle() + " | pages=" + b.getPages() + " | rating=" + b.getRating());
        }

        // Member & Loan objects
        Member reader = new Member("Bakdaulet", 1, 0.0, true);
        Member guest = new Member();
        System.out.println("\nCan " + reader.getFullName() + " borrow (limit 3)? " + reader.canBorrowMore(3));
        reader.addFine(5.0);
        System.out.println("Fine before payment: " + reader.getFineBalance());
        reader.payFine(5.0);
        System.out.println("Fine after payment:  " + reader.getFineBalance());
        System.out.println("Guest active: " + guest.isActive());

        Loan loan = new Loan(cleanCode.getTitle(), 10, 2.0, false);
        loan.advanceDays(7);
        System.out.println("Penalty (allowed 14 days): " + loan.calculatePenalty(14));
        loan.markReturned();
        System.out.println("Loan returned: " + loan.isReturned());

        // Static field via static method using class name
        System.out.println("\nTotal books created: " + Book.getTotalBooksCreated());

        scanner.close();
    }
}

