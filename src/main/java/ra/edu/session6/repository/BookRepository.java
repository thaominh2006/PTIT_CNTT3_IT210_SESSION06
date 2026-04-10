package ra.edu.session6.repository;

import org.springframework.stereotype.Repository;
import ra.edu.session6.model.Book;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class BookRepository {
    public List<Book> books =  new ArrayList<Book>(
            Arrays.asList(
                    new Book(1,"Conan","Okawa",20000),
                    new Book(2,"Lão Hạc","Nam Cao", 25000),
                    new Book(3,"Thúy Kiều", "Nguyễn Du",30000),
                    new Book(4, "Chiếc thuyền đánh cá", "Huy Cận", 40000)
            )
    );
}
