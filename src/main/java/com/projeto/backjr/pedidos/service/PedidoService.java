package com.projeto.backjr.pedidos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.projeto.backjr.Clientes.entity.Cliente;
import com.projeto.backjr.Clientes.repository.ClienteRepository;
import com.projeto.backjr.Produto.entity.Produto;
import com.projeto.backjr.Produto.repository.ProdutoRepository;
import com.projeto.backjr.pedidos.entity.Pedidos;
import com.projeto.backjr.pedidos.repository.PedidosRepository;

@Service
public class PedidoService {

    private final PedidosRepository pedidoRepository;
    private final ProdutoRepository produtoRepository;
    private final ClienteRepository clienteRepository;

   public PedidoService(PedidosRepository pedidoRepository, ProdutoRepository produtoRepository, ClienteRepository clienteRepository) {
        this.pedidoRepository = pedidoRepository;
        this.produtoRepository = produtoRepository;
        this.clienteRepository = clienteRepository;
    }

    public Pedidos criarPedido(Pedidos pedido) {

        
        Cliente clienteReal = clienteRepository.findById(pedido.getCliente().getId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        List<Produto> produtosReais = pedido.getProdutos().stream()
                .map(p -> produtoRepository.findById(p.getId())
                        .orElseThrow(() -> new RuntimeException("Produto não encontrado: id=" + p.getId())))
                .toList();

        double total = produtosReais.stream()
                .mapToDouble(p -> p.getPreco())
                .sum();

        pedido.setCliente(clienteReal);
        pedido.setProdutos(produtosReais);
        pedido.setValorTotal(total);

        return pedidoRepository.save(pedido);
    }

    public List<Pedidos> listarPedidos() {
        return pedidoRepository.findAll(); 
    }

    public Pedidos buscarPorId(Long id) {
        return pedidoRepository.findById(id).orElse(null);
    }

    public void deletarPedido(Long id) {
        pedidoRepository.deleteById(id);
    }
}

