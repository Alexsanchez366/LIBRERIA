
package com.example.libreria.repositories;

import com.example.libreria.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByGenreId(Long genreId);
}