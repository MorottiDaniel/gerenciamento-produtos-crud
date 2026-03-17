package com.morotti.gerenciamento_produtos.repository;

import com.morotti.gerenciamento_produtos.entity.ProdutosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<ProdutosEntity, Long> {
}
