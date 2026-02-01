package com.example.bai_tuan_2.Service;

import com.example.bai_tuan_2.Model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private List<Book> books = new ArrayList<>();
    private Long nextId = 1L;

    // Constructor tạo dữ liệu mẫu sẵn
    public BookService() {
        books.add(new Book(1L, "Lập trình Java", "Nguyễn Văn A"));
        books.add(new Book(2L, "Spring Boot", "Trần Thị B"));
        books.add(new Book(3L, "Clean Code", "Robert C. Martin"));
        books.add(new Book(4L, "Nhà Giả Kim", "Paulo Coelho"));
        nextId = 5L;
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public void addBook(Book book) {
        book.setId(nextId++);
        books.add(book);
    }

    public Optional<Book> getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    public void updateBook(Book updatedBook) {
        books.stream()
                .filter(book -> book.getId().equals(updatedBook.getId()))
                .findFirst()
                .ifPresent(book -> {
                    book.setTitle(updatedBook.getTitle());
                    book.setAuthor(updatedBook.getAuthor());
                });
    }

    public void deleteBook(Long id) {
        books.removeIf(book -> book.getId().equals(id));
    }
}