package com.projeto.backjr.Produto.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projeto.backjr.Produto.entity.Produto;
import com.projeto.backjr.Produto.repository.ProdutoRepository; 


@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto creaProduto(Produto produto){
        return produtoRepository.save(produto);
    }

    public List<Produto> getallProduto(){
        return produtoRepository.findAll();
    }

    public Optional<Produto> BuscaPorId(long id){
        return produtoRepository.findById(id);
    }

    public Produto updateProduto(long id, Produto produtoAtualizado) {
    Produto produtoExistente = produtoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    produtoExistente.setNome(produtoAtualizado.getNome());
    produtoExistente.setPreco(produtoAtualizado.getPreco());
    produtoExistente.setDescricao(produtoAtualizado.getDescricao());

    return produtoRepository.save(produtoExistente);
}
    public void deletar(long id){
        produtoRepository.deleteById(id);
    }

}
