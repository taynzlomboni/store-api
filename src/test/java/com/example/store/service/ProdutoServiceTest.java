package com.example.store.service;

import com.example.store.exception.RecursoNaoEncontradoException;
import com.example.store.model.Produto;
import com.example.store.repository.ProdutoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@DisplayName("ProdutoService")
class ProdutoServiceTest {

    @Mock
    private ProdutoRepository produtoRepository;

    @InjectMocks
    private ProdutoService produtoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("deve criar produto com sucesso")
    void testCriarProdutoComSucesso() {
        Produto produto = Produto.builder()
                .nome("Notebook")
                .descricao("Notebook de alta performance")
                .preco(2999.99)
                .build();

        when(produtoRepository.save(any(Produto.class))).thenReturn(produto);

        Produto resultado = produtoService.criar(produto);

        assertNotNull(resultado);
        assertEquals("Notebook", resultado.getNome());
        verify(produtoRepository).save(any(Produto.class));
    }

    @Test
    @DisplayName("deve obter produto por ID com sucesso")
    void testObterProdutoPorIdComSucesso() {
        Produto produto = Produto.builder()
                .id(1L)
                .nome("Notebook")
                .preco(2999.99)
                .build();

        when(produtoRepository.findById(1L)).thenReturn(Optional.of(produto));

        Produto resultado = produtoService.obterPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
    }

    @Test
    @DisplayName("deve lançar exceção ao obter produto inexistente")
    void testObterProdutoInexistente() {
        when(produtoRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class, () -> produtoService.obterPorId(999L));
    }
}
