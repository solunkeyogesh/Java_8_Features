package com.main.java.optional;
import java.util.List;

public class BookRepository {

    public static List<Book> getAllBooks() {
        return List.of(
            new Book("Harry Potter and the Philosopher's Stone", "Fantasy", 120_000_000, "Fiction",
                new Author[]{new Author("J.K. Rowling", "British")}),

            new Book("The Hobbit", "Fantasy", 100_000_000, "Fiction",
                new Author[]{new Author("J.R.R. Tolkien", "British")}),

            new Book("A Game of Thrones", "Fantasy", 90_000_000, "Fiction",
                new Author[]{new Author("George R.R. Martin", "American")}),

            new Book("The Da Vinci Code", "Thriller", 80_000_000, "Mystery",
                new Author[]{new Author("Dan Brown", "American")}),

            new Book("To Kill a Mockingbird", "Drama", 40_000_000, "Classic",
                new Author[]{new Author("Harper Lee", "American")}),

            new Book("The Alchemist", "Adventure", 65_000_000, "Philosophy",
                new Author[]{new Author("Paulo Coelho", "Brazilian")}),

            new Book("1984", "Dystopian", 30_000_000, "Classic",
                new Author[]{new Author("George Orwell", "British")}),

            new Book("The Book Thief", "Historical Fiction", 20_000_000, "Literature",
                new Author[]{new Author("Markus Zusak", "Australian")}),

            new Book("Pride and Prejudice", "Romance", 25_000_000, "Classic",
                new Author[]{new Author("Jane Austen", "British")}),

            new Book("The Shining", "Horror", 15_000_000, "Thriller",
                new Author[]{new Author("Stephen King", "American")})
        );
    }
}