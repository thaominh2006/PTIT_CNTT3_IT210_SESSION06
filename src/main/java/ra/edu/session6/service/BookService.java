package ra.edu.session6.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.session6.model.Book;
import ra.edu.session6.repository.BookRepository;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;
    public List<Book> findAll(){
        return bookRepository.books;
    }
    public Book findOne(int id){
        return bookRepository.books.get(id);
    }
}
