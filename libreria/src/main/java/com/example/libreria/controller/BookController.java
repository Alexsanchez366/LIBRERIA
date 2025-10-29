
package com.example.libreria.controller;


import com.example.libreria.Entity.Book;
import com.example.libreria.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookRepository repo;

    @GetMapping
    public List<Book> getBooks(@RequestParam(required = false) Long genre) {
        if (genre != null) return repo.findByGenreId(genre);
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book updated) {
        return repo.findById(id).map(book -> {
            book.setName(updated.getName());
            book.setSummary(updated.getSummary());
            book.setPrice(updated.getPrice());
            book.setImage(updated.getImage());
            return ResponseEntity.ok(repo.save(book));
        }).orElse(ResponseEntity.notFound().build());
    }
}