package com.joaolucas.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.joaolucas.biblioteca.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}