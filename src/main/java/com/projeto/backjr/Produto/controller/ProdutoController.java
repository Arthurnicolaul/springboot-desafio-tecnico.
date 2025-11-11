package com.projeto.backjr.Produto.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projeto.backjr.Produto.entity.Produto;
import com.projeto.backjr.Produto.service.ProdutoService;

import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<Produto> creatProduto(@RequestBody Produto produto){
        return new ResponseEntity<Produto>(produtoService.creaProduto(produto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Produto>> getAllProduto(){
        return new ResponseEntity<List<Produto>>(produtoService.getallProduto(), HttpStatus.OK);
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Produto> updateProduto(@PathVariable("id") long id, @RequestBody Produto produto){
        return new ResponseEntity<Produto>(produtoService.updateProduto(id, produto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteProduto(@PathVariable("id") long id){
        produtoService.deletar(id);
        return new ResponseEntity<HttpStatus>(HttpStatus.OK);
    }
}
