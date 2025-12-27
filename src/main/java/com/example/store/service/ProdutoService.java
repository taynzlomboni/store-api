package com.example.store.service;

import com.example.store.exception.RecursoNaoEncontradoException;
import com.example.store.model.Produto;
import com.example.store.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public Produto criar(Produto produto) {
        log.info("Criando novo produto: {}", produto.getNome());
        return produtoRepository.save(produto);
    }

    public Produto obterPorId(Long id) {
        log.info("Obtendo produto com id: {}", id);
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado com id: " + id));
    }

    public List<Produto> obterTodos() {
        log.info("Obtendo todos os produtos");
        return produtoRepository.findAll();
    }

    public List<Produto> buscarPorNome(String nome) {
        log.info("Buscando produtos com nome contendo: {}", nome);
        return produtoRepository.findByNomeContainingIgnoreCase(nome);
    }

    public Produto atualizar(Long id, Produto produtoAtualizado) {
        Produto produto = obterPorId(id);
        
        produto.setNome(produtoAtualizado.getNome());
        produto.setDescricao(produtoAtualizado.getDescricao());
        produto.setPreco(produtoAtualizado.getPreco());
        
        log.info("Atualizando produto: {}", id);
        return produtoRepository.save(produto);
    }

    public void deletar(Long id) {
        obterPorId(id);
        log.info("Deletando produto: {}", id);
        produtoRepository.deleteById(id);
    }
}
