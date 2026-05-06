package com.joaolucas.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.joaolucas.biblioteca.model.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}