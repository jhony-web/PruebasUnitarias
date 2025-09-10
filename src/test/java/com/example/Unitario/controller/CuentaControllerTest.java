package com.example.Unitario.controller;

import com.example.Unitario.models.Cuenta;
import com.example.Unitario.service.CuentaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class CuentaControllerTest {

    private MockMvc mockMvc;

    @InjectMocks
    private CuentaController cuentaController;

    @Mock
    private CuentaService cuentaService;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(cuentaController).build();
    }

    @Test
    void obtenerCuentaPorId_cuentaExiste_retorna200() throws Exception {
        Long id = 1L;
        Cuenta cuenta = new Cuenta();
        cuenta.setId(id);
        cuenta.setNombre("Pedro");
        cuenta.setSaldo(new BigDecimal("20"));


        when(cuentaService.findById(id)).thenReturn(Optional.of(cuenta));


        mockMvc.perform(get("/api/v1/cuentas/{id}", id)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.saldo").value(20));
    }
}
