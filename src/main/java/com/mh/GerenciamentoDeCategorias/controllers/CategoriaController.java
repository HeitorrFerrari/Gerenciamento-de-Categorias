package com.mh.GerenciamentoDeCategorias.controllers;


import com.mh.GerenciamentoDeCategorias.models.CategoriaModel;
import com.mh.GerenciamentoDeCategorias.services.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(path = "/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @PostMapping
    public ResponseEntity<CategoriaModel> criarPedido(@RequestBody CategoriaModel categoriaModel){
        CategoriaModel request = categoriaService.criarCategoria(categoriaModel);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(categoriaModel.getId())
                .toUri();
        return ResponseEntity.created(uri).body(request);
    }


    @GetMapping
    public ResponseEntity<List<CategoriaModel>> buscarCategorias(){
        List<CategoriaModel> request = categoriaService.buscarCategorias();
        return ResponseEntity.ok().body(request);
    }

    @GetMapping("/{id}")
    public CategoriaModel buscarId(@PathVariable Long id) {
        return categoriaService.buscarId(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?>deletarCategoria (@PathVariable Long id){
        categoriaService.deletarCategoria(id);
        return ResponseEntity.noContent().build();
    }
}
