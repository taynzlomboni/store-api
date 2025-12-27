package com.example.store.mapper;

import com.example.store.dto.ClienteDTO;
import com.example.store.model.Cliente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ClienteMapper")
class ClienteMapperTest {

    private ClienteMapper clienteMapper;

    @BeforeEach
    void setUp() {
        clienteMapper = new ClienteMapper();
    }

    @Test
    @DisplayName("deve converter Cliente para ClienteDTO")
    void testToDTOComSucesso() {
        Cliente cliente = Cliente.builder()
                .id(1L)
                .nome("João Silva")
                .email("joao@example.com")
                .build();

        ClienteDTO dto = clienteMapper.toDTO(cliente);

        assertNotNull(dto);
        assertEquals(1L, dto.getId());
        assertEquals("João Silva", dto.getNome());
        assertEquals("joao@example.com", dto.getEmail());
    }

    @Test
    @DisplayName("deve converter ClienteDTO para Cliente")
    void testToEntityComSucesso() {
        ClienteDTO dto = ClienteDTO.builder()
                .id(1L)
                .nome("João Silva")
                .email("joao@example.com")
                .build();

        Cliente cliente = clienteMapper.toEntity(dto);

        assertNotNull(cliente);
        assertEquals(1L, cliente.getId());
        assertEquals("João Silva", cliente.getNome());
        assertEquals("joao@example.com", cliente.getEmail());
    }

    @Test
    @DisplayName("deve retornar null quando converter null")
    void testMapperComNull() {
        assertNull(clienteMapper.toDTO(null));
        assertNull(clienteMapper.toEntity(null));
    }
}
