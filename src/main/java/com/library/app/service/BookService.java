package com.library.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.app.model.Book;
import com.library.app.repository.BookRepository;

@Service
public class BookService{
    @Autowired
    BookRepository repository;

    public Book addPhysical(Book b){
        b.setIsDigital(false);
        return repository.save(b);
    }

    public Book addDigital(Book b){
        b.setIsDigital(true);
        return repository.save(b);
    }

    public List<Book> getAllBooks(){
        return repository.findAll();
    }

    public Book getABook(Long id){
        return repository.findById(id).orElseThrow(()->new RuntimeException("book not found"));
    }

    public void deleteBook(Long id){
        repository.deleteById(id);
    }

    public Book updateBook(Book b){
        Book e = repository.findById(b.getId()).orElseThrow(() -> new RuntimeException("Book Not Found"));
        e.setTitle(b.getTitle());
        e.setIsDigital(b.getIsDigital());
        return repository.save(e);
    }
}
