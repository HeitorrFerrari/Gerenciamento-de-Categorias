package com.mh.GerenciamentoDeCategorias.repositories;

import com.mh.GerenciamentoDeCategorias.models.CategoriaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<CategoriaModel, Long> {
}
