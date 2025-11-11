package com.projeto.backjr.pedidos.controller;

import org.springframework.web.bind.annotation.*;

import com.projeto.backjr.pedidos.entity.Pedidos;
import com.projeto.backjr.pedidos.service.PedidoService;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public Pedidos criar(@RequestBody Pedidos pedido) {
        return pedidoService.criarPedido(pedido);
    }

    @GetMapping
    public List<Pedidos> listar() {
        return pedidoService.listarPedidos();
    }

    @GetMapping("/{id}")
    public Pedidos buscar(@PathVariable Long id) {
        return pedidoService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        pedidoService.deletarPedido(id);
    }
}