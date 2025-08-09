package com.lambda.practise;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class BookStoreDemo {
    public static void main(String[] args) {
        List<Book> books = BookRepository.getAllBooks();

       // books.forEach(System.out::println);
        
        
        List<Book> bookAuthorNamesBritish= books.stream()
        				.filter(book -> Arrays.stream(book.authors())
        				.anyMatch(author ->author.nationality().equalsIgnoreCase("British")))
        				.collect(Collectors.toList());
        
        List<String> bookAuthorNamesBritish1 = books.stream()
        		.flatMap(x -> Arrays.stream(x.authors()))
        		.map(Author::name)
        		.distinct()
        		.collect(Collectors.toList());
        
        List<Author> bookAuthorNamesBritish2 = books.stream()
        		.flatMap(x -> Arrays.stream(x.authors()))
        		.filter(a->a.nationality().equalsIgnoreCase("British"))
        		.collect(Collectors.toList());
        bookAuthorNamesBritish2.forEach(System.out::println);
        
        
		/*
		 * int totalSold = books.stream() //.filter(s -> s.sales() > 40_000_000)
		 * .mapToInt(Book::sales) .sum();
		 * 
		 * 
		 * Map<String, List<Book>> grpByGenre = books.stream()
		 * .collect(Collectors.groupingBy(Book::genre));
		 * 
		 * grpByGenre.forEach((g,grpby)->{ System.out.println(g); grpby.forEach(x->
		 * System.out.println("→ "+x)); });
		 */
//        
//        List<Book> britishAuthorBooks = books.stream()
//        	    .filter(book ->
//	        	    Arrays.stream(book.authors())
//	        	    .anyMatch(author -> author.nationality().equalsIgnoreCase("British")))
//        	    .collect(Collectors.toList());

//        	britishAuthorBooks.forEach(System.out::println);
        
    }
}
