package com.morotti.gerenciamento_produtos.controller;

import com.morotti.gerenciamento_produtos.entity.ProdutoEntity;
import com.morotti.gerenciamento_produtos.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<ProdutoEntity> criarProduto(@RequestBody ProdutoEntity entity){
        ProdutoEntity produto = produtoService.criarProduto(entity);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri().path("/{id}").buildAndExpand(entity.getId()).toUri();
        return ResponseEntity.created(uri).body(produto);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoEntity>> findAll(){
        List<ProdutoEntity> entityList = produtoService.findAll();
        return ResponseEntity.ok().body(entityList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoEntity> buscarPorId(@PathVariable Long id){
        try {
            ProdutoEntity entity = produtoService.buscarPorId(id);
            return ResponseEntity.ok().body(entity);
        } catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarProduto(@PathVariable Long id){
        produtoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
