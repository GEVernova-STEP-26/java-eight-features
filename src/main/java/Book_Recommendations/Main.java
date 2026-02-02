package Book_Recommendations;

import java.util.*;
import java.util.stream.*;

public class Main {

    public static void main(String[] args) {

        List<Book> books = Arrays.asList(
                new Book("Dune", "Frank", "Science Fiction", 4.5),
                new Book("The Hobbit", "Tolkien", "Fantasy", 4.8),
                new Book("Brave New World", "Huxley", "Science Fiction", 4.2),
                new Book("A Canticle for Leibowitz", "Miller", "Science Fiction", 4.0)
        );

        List<BookRecommendation> recommendations =
                books.stream()
                        .filter(b -> b.getGenre().equals("Science Fiction"))
                        .filter(b -> b.getRating() > 4.0)
                        .sorted(Comparator.comparingDouble(Book::getRating).reversed())
                        .limit(10)
                        //tired this, after 11th, the prev least was indeed getting removed
                        .map(b -> new BookRecommendation(b.getTitle(), b.getRating()))
                        .collect(Collectors.toList());

        recommendations.forEach(System.out::println);
    }
}
