package com.library.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.library.app.model.Book;
import com.library.app.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController{
    @Autowired
    BookService service;

    @PostMapping("/digital")
    public Book addDigital(@RequestBody Book b){
        return service.addDigital(b);
    }

    @PostMapping("/physical")
    public Book addPhysical(@RequestBody Book b){
        return service.addPhysical(b);
    }

    @GetMapping
    public List<Book> getAll(){
        return service.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id){
        return service.getABook(id);
    }

    @DeleteMapping("/{id}")
    public String deleteABook(@PathVariable Long id){
        service.deleteBook(id);
        return "book with id "+id+" is deleted";
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id,@RequestBody Book b){
        b.setId(id);
        return service.updateBook(b);
    }
}
