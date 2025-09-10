package com.example.Unitario.service;

import com.example.Unitario.models.Cuenta;

import java.math.BigDecimal;
import java.util.Optional;

public interface CuentaService {

   Optional<Cuenta> findById(Long id);

   BigDecimal revisarTranferencia(Long Id);

   BigDecimal revisarSaldo(Long Id);

   void trasferir(Long numeroCuentaOrigen,
                  Long numeroCuentaDestino,
                  BigDecimal monto,
                  Long bancoId);

}
