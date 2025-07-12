package com.exercise6;

import java.util.Arrays;
import java.util.Comparator;

public class LibraryManagementSystem {
    static Book[] books = {
            new Book(101, "Data Structures", "Alice Smith"),
            new Book(102, "Algorithms", "Bob Johnson"),
            new Book(103, "Java Basics", "Charlie Brown"),
            new Book(104, "Python Programming", "David Miller"),
            new Book(105, "Artificial Intelligence", "Eve Davis")
    };

    public static void linearSearch(String searchTitle) {
        boolean found = false;
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(searchTitle)) {
                System.out.println("Book found using Linear Search:");
                b.printBook();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Book not found using Linear Search.");
        }
    }

    public static void binarySearch(String searchTitle) {
        Arrays.sort(books, Comparator.comparing(book -> book.title.toLowerCase()));

        int low = 0, high = books.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int compare = books[mid].title.compareToIgnoreCase(searchTitle);

            if (compare == 0) {
                System.out.println("Book found using Binary Search:");
                books[mid].printBook();
                return;
            } else if (compare < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Book not found using Binary Search.");
    }

    public static void displayBooks() {
        System.out.println("Book List:");
        for (Book b : books) {
            b.printBook();
        }
    }

    public static void main(String[] args) {
        displayBooks();

        System.out.println();
        linearSearch("Python Programming");

        System.out.println();
        binarySearch("Python Programming");

        System.out.println();
        binarySearch("C++ Programming");
    }
}
