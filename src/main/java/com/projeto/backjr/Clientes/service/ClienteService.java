package com.projeto.backjr.Clientes.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projeto.backjr.Clientes.entity.Cliente;
import com.projeto.backjr.Clientes.repository.ClienteRepository;


@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public Cliente creatCliente(Cliente cliente){
        return clienteRepository.save(cliente);
    }

    public List<Cliente> getallClientes(){
        return clienteRepository.findAll();
    }

    public Optional<Cliente> BuscaPorId(long id){
        return clienteRepository.findById(id);
    }

    public Cliente updateCliente(long id, Cliente clienteAtualizado) {
    Cliente produtoExistente = clienteRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("cliente não encontrado"));
    produtoExistente.setNome(clienteAtualizado.getNome());
    produtoExistente.setEmail(clienteAtualizado.getEmail());
    return clienteRepository.save(produtoExistente);
    }
    
    public void deletar(long id){
        clienteRepository.deleteById(id);
    }
}