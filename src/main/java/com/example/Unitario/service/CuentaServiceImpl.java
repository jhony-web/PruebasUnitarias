package com.example.Unitario.service;

import com.example.Unitario.models.Banco;
import com.example.Unitario.models.Cuenta;
import com.example.Unitario.repository.BancoRepository;
import com.example.Unitario.repository.CuentaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class CuentaServiceImpl implements CuentaService {

    private final CuentaRepository cuentaRepository;
    private final BancoRepository bancoRepository;


    public CuentaServiceImpl(CuentaRepository cuentaRepository, BancoRepository bancoRepository) {
        this.cuentaRepository = cuentaRepository;
        this.bancoRepository = bancoRepository;
    }

    @Override
    public Optional<Cuenta> findById(Long id) {
        return this.cuentaRepository.findById(id);
    }

    @Override
    public BigDecimal revisarTranferencia(Long Id) {
        Banco banco = this.bancoRepository.findByID(Id);
        return banco.getTotalTransferencia();
    }

    @Override
    public BigDecimal revisarSaldo(Long Id) {
        return this.cuentaRepository.findById(Id)
                .map(Cuenta::getSaldo)
                .orElse(BigDecimal.ZERO);
    }

    @Override
    public void trasferir(Long numeroCuentaOrigen, Long numeroCuentaDestino, BigDecimal monto, Long bancoId) {
        Cuenta cuentaOrigen = this.cuentaRepository.findById(numeroCuentaOrigen).orElseThrow();
        Cuenta cuentaDestino = this.cuentaRepository.findById(numeroCuentaDestino).orElseThrow();
        
        cuentaOrigen.setSaldo(cuentaOrigen.getSaldo().subtract(monto));
        cuentaDestino.setSaldo(cuentaDestino.getSaldo().add(monto));


        cuentaRepository.update(cuentaOrigen);
        cuentaRepository.update(cuentaDestino);

        Banco banco = this.bancoRepository.findByID(bancoId);
        banco.setTotalTransferencia(banco.getTotalTransferencia().add(BigDecimal.ONE));
        bancoRepository.update(banco);
    }
}