package com.morotti.gerenciamento_produtos.service;

import com.morotti.gerenciamento_produtos.entity.ProdutoEntity;
import com.morotti.gerenciamento_produtos.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoEntity criarProduto(ProdutoEntity entity){
        return produtoRepository.save(entity);
    }

    public List<ProdutoEntity> findAll(){
        return produtoRepository.findAll();
    }

    public ProdutoEntity buscarPorId(Long id){
        return produtoRepository.findById(id).get();
    }

    public void deletar(Long id){
        produtoRepository.deleteById(id);
    }
}
