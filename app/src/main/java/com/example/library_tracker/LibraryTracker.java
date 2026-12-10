package com.example.library_tracker;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LibraryTracker {
    private static final String FILE_NAME = "books.json";

    public static void print_banner() {
        System.out.println("===   University Library Manager   ===");
        System.out.println("===   Library Tracker System v2.0    ===");
        System.out.println("========================================");
    }

    public static void addBook(String id, String title, String author) {
        if (title == null || title.trim().length() == 0) {
            System.out.println("Error: Book title cannot be empty.");
            return;
        }
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            String jsonEntry = String.format("{\"id\": \"%s\", \"title\": \"%s\", \"author\": \"%s\"}", id, title, author);
            bw.write(jsonEntry);
            bw.newLine();
            System.out.println("Added book: " + title);
        } catch (IOException e) {
            System.out.println("Error adding book: " + e.getMessage());
        }
    }

    public static void listBooks() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No books available in library.");
            return;
        }

        System.out.println("\n--- Current Books in Library ---");
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().length() > 0) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading books: " + e.getMessage());
        }
    }

    public static void searchBook(String keyword) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("Library is empty.");
            return;
        }

        System.out.println("\n--- Search Results for: " + keyword + " ---");
        boolean found = false;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.toLowerCase().contains(keyword.toLowerCase())) {
                    System.out.println("Found: " + line);
                    found = true;
                }
            }
            if (!found) {
                System.out.println("No matching book found.");
            }
        } catch (IOException e) {
            System.out.println("Error searching book: " + e.getMessage());
        }
    }

    public static void removeBook(String titleToRemove) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("Library is empty.");
            return;
        }

        List<String> updatedBooks = new ArrayList<>();
        boolean removed = false;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.toLowerCase().contains(titleToRemove.toLowerCase())) {
                    removed = true;
                } else if (line.trim().length() > 0) {
                    updatedBooks.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (String book : updatedBooks) {
                bw.write(book);
                bw.newLine();
            }
            if (removed) {
                System.out.println("Removed book matching: " + titleToRemove);
            } else {
                System.out.println("Book not found to remove: " + titleToRemove);
            }
        } catch (IOException e) {
            System.out.println("Error updating file: " + e.getMessage());
        }
    }
    public static void countBooks() {
     File file = new File(FILE_NAME);
     if (!file.exists()) {
         System.out.println("Total books: 0");
         return;
     }
     int count = 0;
     try (BufferedReader br = new BufferedReader(new FileReader(file))) {
         while (br.readLine() != null) {
             count++;
         }
         System.out.println("Total books in library: " + count);
     } catch (IOException e) {
         System.out.println("Error counting books: " + e.getMessage());
     }
 }

    public static void main(String[] args) {
        print_banner();
        addBook("1", "Clean Code", "Robert C. Martin");
        addBook("2", "The Pragmatic Programmer", "Andrew Hunt");
        listBooks();
        searchBook("Clean");
        removeBook("Clean Code");
        listBooks();
    }
}
