
package com.example.libreria.controller;



import com.example.libreria.repositories.BookRepository;
import com.example.libreria.repositories.GenreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @Autowired
    private GenreRepository genreRepo;

    @Autowired
    private BookRepository bookRepo;

    @GetMapping("/")
    public String home(@RequestParam(required = false) Long genre, Model model) {
        model.addAttribute("genres", genreRepo.findAll());
        if (genre != null)
            model.addAttribute("books", bookRepo.findByGenreId(genre));
        else
            model.addAttribute("books", bookRepo.findAll());
        return "index";
    }
}