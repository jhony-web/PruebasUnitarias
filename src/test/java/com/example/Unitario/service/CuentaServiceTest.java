package com.example.Unitario.service;

import com.example.Unitario.models.Cuenta;
import com.example.Unitario.repository.BancoRepository;
import com.example.Unitario.repository.CuentaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.math.BigDecimal;
import java.util.Optional;

import static org.mockito.Mockito.*;

class CuentaServiceTest {

    @Test
    void testRevisarSaldo() {
        // Arrange: mocks
        CuentaRepository cuentaRepository = mock(CuentaRepository.class);
        BancoRepository bancoRepository = mock(BancoRepository.class);

        when(cuentaRepository.findById(20L))
                .thenReturn(Optional.of(new Cuenta(20L, "marcelo", new BigDecimal("15"))));

        // Crear servicio con mocks
        CuentaServiceImpl service = new CuentaServiceImpl(cuentaRepository, bancoRepository);

        // Act
        BigDecimal saldo = service.revisarSaldo(20L);

        // Assert
        Assertions.assertEquals("15", saldo.toString());
        verify(cuentaRepository).findById(20L);
    }
}