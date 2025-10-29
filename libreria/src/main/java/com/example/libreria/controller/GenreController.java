
package com.example.libreria.controller;


import com.example.libreria.Entity.Genre;
import com.example.libreria.repositories.GenreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
public class GenreController {
    @Autowired
    private GenreRepository repo;

    @GetMapping
    public List<Genre> getGenres() {
        return repo.findAll();
    }
}