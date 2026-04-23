package com.pluralsight;

import java.util.Scanner;

public class NeighborhoodLibrary {

    private static Book[] books = new Book[20];
    public static int numBooks = 20;

    public static void main(String[] args) {

        // Initialize books
        books[0] = new Book(200, "133-2-897345-09-1", "Pride and Prejudice");
        books[1] = new Book(201, "133-2-897345-09-2", "Sense and Sensibility");
        books[2] = new Book(202, "133-2-897345-09-3", "The Invisible Life of Addie LaRue");
        books[3] = new Book(203, "133-2-897345-09-4", "Caraval");
        books[4] = new Book(204, "133-2-897345-09-5", "Shatter Me");
        books[5] = new Book(205, "133-2-897345-09-6", "Little House on the Prairie");
        books[6] = new Book(206, "133-2-897345-09-7", "Hilda");
        books[7] = new Book(207, "133-2-897345-09-8", "Cinder");
        books[8] = new Book(208, "133-2-897345-09-9", "Selection");
        books[9] = new Book(209, "133-2-897345-10-0", "A Court of Thorns and Roses");
        books[10] = new Book(210, "133-2-897345-10-1", "They Both Die at the End");
        books[11] = new Book(211, "133-2-897345-10-2", "Percy Jackson");
        books[12] = new Book(212, "133-2-897345-10-3", "Circe");
        books[13] = new Book(213, "133-2-897345-10-4", "The Song of Achilles");
        books[14] = new Book(214, "133-2-897345-10-5", "It Ends With Us");
        books[15] = new Book(215, "133-2-897345-10-6", "Little Women");
        books[16] = new Book(216, "133-2-897345-10-7", "A Wrinkle in Time");
        books[17] = new Book(217, "133-2-897345-10-8", "Project 1065");
        books[18] = new Book(218, "133-2-897345-10-9", "Refugee");
        books[19] = new Book(219, "133-2-897345-10-10", "Island of the Blue Dolphins");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Neighborhood Library!");

        boolean isDone = false;

        while (!isDone) {
            System.out.println("\n---------------------------------------");
            System.out.println("1 - Show available books");
            System.out.println("2 - Show checked out books");
            System.out.println("3 - Exit");

            int command = scanner.nextInt();
            scanner.nextLine(); // fix input bug

            switch (command) {
                case 1:
                    showAvailableBooks(scanner);
                    break;
                case 2:
                    showCheckedOutBooks(scanner);
                    break;
                case 3:
                    System.out.println("Goodbye Reader!");
                    isDone = true;
                    break;
                default:
                    System.out.println("Invalid command");
            }
        }
    }

    public static void showAvailableBooks(Scanner scanner) {
        System.out.println("\nAvailable Books:");

        for (int i = 0; i < numBooks; i++) {
            if (!books[i].isCheckedOut()) {
                System.out.println("ID: " + books[i].getId() +
                        " | Title: " + books[i].getTitle());
            }
        }

        System.out.println("\nC - Check out a book");
        System.out.println("X - Exit");

        String command = scanner.nextLine();

        if (command.equalsIgnoreCase("C")) {
            checkOut(scanner);
        }
    }

    public static void showCheckedOutBooks(Scanner scanner) {
        System.out.println("\nChecked Out Books:");

        for (int i = 0; i < numBooks; i++) {
            if (books[i].isCheckedOut()) {
                System.out.println("ID: " + books[i].getId() +
                        " | Title: " + books[i].getTitle() +
                        " | Checked out to: " + books[i].getCheckedOutTo());
            }
        }

        System.out.println("\nC - Check in a book");
        System.out.println("X - Exit");

        String command = scanner.nextLine();

        if (command.equalsIgnoreCase("C")) {
            checkIn(scanner);
        }
    }

    public static void checkOut(Scanner scanner) {
        System.out.println("Enter your name:");
        String name = scanner.nextLine();

        System.out.println("Enter the book ID:");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < numBooks; i++) {
            if (books[i].getId() == id && !books[i].isCheckedOut()) {
                books[i].checkOut(name);
                System.out.println("You checked out: " + books[i].getTitle());
                return;
            }
        }

        System.out.println("Book not available.");
    }

    public static void checkIn(Scanner scanner) {
        System.out.println("Enter the book ID:");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < numBooks; i++) {
            if (books[i].getId() == id && books[i].isCheckedOut()) {
                books[i].checkIn();
                System.out.println("Book checked in.");
                return;
            }
        }

        System.out.println("Invalid book ID.");
    }
}