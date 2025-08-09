package com.main.java.optional;

import java.util.List;
import java.util.Optional;

public class OptionalDemo {

    public static void main(String[] args) {

        List<Book> books = BookRepository.getAllBooks();

        // ✅ 1. Optional.of
        Optional<Book> optBook = Optional.of(books.get(0));
        System.out.println("1. Optional.of: " + optBook);

        // ✅ 2. Optional.ofNullable
        Book maybeBook = null;
        Optional<Book> optionalNullable = Optional.ofNullable(maybeBook);
        System.out.println("2. Optional.ofNullable: " + optionalNullable);

        // ✅ 3. Optional.empty
        Optional<Book> emptyOptional = Optional.empty();
        System.out.println("3. Optional.empty: " + emptyOptional);

        // ✅ 4. isPresent() and get() – not recommended
        if (optBook.isPresent()) {
            System.out.println("4. isPresent & get: " + optBook.get().title());
        }

        // ✅ 5. ifPresent()
        optionalNullable.ifPresent(b -> System.out.println("5. ifPresent: " + b));

        // ✅ 6. orElse()
        Book defaultBook = new Book("Default Book", "None", 0, "None", new Author[0]);
        Book result = optionalNullable.orElse(defaultBook);
        System.out.println("6. orElse: " + result);

        // ✅ 7. orElseGet()
        Book resultLazy = optionalNullable.orElseGet(() ->
                new Book("Generated Book", "Sci-Fi", 10, "Fiction", new Author[0]));
        System.out.println("7. orElseGet: " + resultLazy);

        // ✅ 8. orElseThrow()
        try {
            Book willThrow = optionalNullable.orElseThrow(() -> new RuntimeException("Book not found!"));
        } catch (Exception e) {
            System.out.println("8. orElseThrow: " + e.getMessage());
        }

        // ✅ 9. filter()
        Optional<Book> filtered = optBook.filter(b -> b.sales() > 100_000_000);
        System.out.println("9. filter (sales > 100M): " + filtered);

        // ✅ 10. map()
        Optional<String> mapped = optBook.map(Book::genre);
        System.out.println("10. map (to genre): " + mapped);

        // ✅ 11. flatMap()
        Optional<String> authorName = optBook
                .flatMap(book -> getPrimaryAuthor(book)) // returns Optional<String>
                .map(String::toUpperCase);
        System.out.println("11. flatMap + map (author name uppercase): " + authorName);

        // ✅ 12. Chaining Optionals (combined logic)
        String authorNationality = optBook
                .flatMap(OptionalDemo::getPrimaryAuthorObject)
                .map(Author::nationality)
                .orElse("Unknown");

        System.out.println("12. Chaining optional: Author nationality = " + authorNationality);
    }

    // Utility method that returns Optional
    private static Optional<String> getPrimaryAuthor(Book book) {
        if (book.authors() != null && book.authors().length > 0) {
            return Optional.of(book.authors()[0].name());
        }
        return Optional.empty();
    }

    private static Optional<Author> getPrimaryAuthorObject(Book book) {
        if (book.authors() != null && book.authors().length > 0) {
            return Optional.of(book.authors()[0]);
        }
        return Optional.empty();
    }
}
