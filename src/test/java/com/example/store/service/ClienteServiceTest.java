package com.example.store.service;

import com.example.store.exception.ClienteJaExisteException;
import com.example.store.exception.RecursoNaoEncontradoException;
import com.example.store.model.Cliente;
import com.example.store.repository.ClienteRepository;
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

@DisplayName("ClienteService")
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("deve criar cliente com sucesso")
    void testCriarClienteComSucesso() {
        Cliente cliente = Cliente.builder()
                .nome("João Silva")
                .email("joao@example.com")
                .build();

        when(clienteRepository.existsByEmail(cliente.getEmail())).thenReturn(false);
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);

        Cliente resultado = clienteService.criar(cliente);

        assertNotNull(resultado);
        assertEquals("João Silva", resultado.getNome());
        verify(clienteRepository).save(any(Cliente.class));
    }

    @Test
    @DisplayName("deve lançar exceção ao criar cliente com email duplicado")
    void testCriarClienteComEmailDuplicado() {
        Cliente cliente = Cliente.builder()
                .nome("João Silva")
                .email("joao@example.com")
                .build();

        when(clienteRepository.existsByEmail(cliente.getEmail())).thenReturn(true);

        assertThrows(ClienteJaExisteException.class, () -> clienteService.criar(cliente));
        verify(clienteRepository, never()).save(any(Cliente.class));
    }

    @Test
    @DisplayName("deve obter cliente por ID com sucesso")
    void testObterClientePorIdComSucesso() {
        Cliente cliente = Cliente.builder()
                .id(1L)
                .nome("João Silva")
                .email("joao@example.com")
                .build();

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));

        Cliente resultado = clienteService.obterPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
    }

    @Test
    @DisplayName("deve lançar exceção ao obter cliente inexistente")
    void testObterClienteInexistente() {
        when(clienteRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class, () -> clienteService.obterPorId(999L));
    }
}
