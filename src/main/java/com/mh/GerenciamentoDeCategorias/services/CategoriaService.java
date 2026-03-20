package com.mh.GerenciamentoDeCategorias.services;

import com.mh.GerenciamentoDeCategorias.models.CategoriaModel;
import com.mh.GerenciamentoDeCategorias.repositories.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<CategoriaModel> buscarCategorias(){
        return categoriaRepository.findAll();
    }
    public CategoriaModel criarCategoria(CategoriaModel categoriaModel) {
        return categoriaRepository.save(categoriaModel);
    }
    public CategoriaModel buscarId (Long id) {
        return categoriaRepository.findById(id).get();
    }
    public void deletarCategoria (Long id) {
        categoriaRepository.deleteById(id);
    }
}
