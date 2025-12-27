package com.example.store.service;

import com.example.store.exception.RecursoNaoEncontradoException;
import com.example.store.exception.ClienteJaExisteException;
import com.example.store.model.Cliente;
import com.example.store.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public Cliente criar(Cliente cliente) {
        if (clienteRepository.existsByEmail(cliente.getEmail())) {
            log.warn("Tentativa de criar cliente com email duplicado: {}", cliente.getEmail());
            throw new ClienteJaExisteException("Cliente com email " + cliente.getEmail() + " já existe");
        }
        log.info("Criando novo cliente: {}", cliente.getEmail());
        return clienteRepository.save(cliente);
    }

    public Cliente obterPorId(Long id) {
        log.info("Obtendo cliente com id: {}", id);
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado com id: " + id));
    }

    public List<Cliente> obterTodos() {
        log.info("Obtendo todos os clientes");
        return clienteRepository.findAll();
    }

    public Cliente atualizar(Long id, Cliente clienteAtualizado) {
        Cliente cliente = obterPorId(id);
        
        if (!cliente.getEmail().equals(clienteAtualizado.getEmail()) &&
            clienteRepository.existsByEmail(clienteAtualizado.getEmail())) {
            throw new ClienteJaExisteException("Email já cadastrado");
        }
        
        cliente.setNome(clienteAtualizado.getNome());
        cliente.setEmail(clienteAtualizado.getEmail());
        
        log.info("Atualizando cliente: {}", id);
        return clienteRepository.save(cliente);
    }

    public void deletar(Long id) {
        obterPorId(id);
        log.info("Deletando cliente: {}", id);
        clienteRepository.deleteById(id);
    }
}
