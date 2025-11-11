package com.projeto.backjr.Produto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.projeto.backjr.Produto.entity.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}