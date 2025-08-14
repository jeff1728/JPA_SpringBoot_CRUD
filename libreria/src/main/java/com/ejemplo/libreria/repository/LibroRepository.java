package com.ejemplo.libreria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ejemplo.libreria.model.Libro;

public interface LibroRepository extends JpaRepository<Libro, Long> {
}
