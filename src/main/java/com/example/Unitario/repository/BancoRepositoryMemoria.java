package com.example.Unitario.repository;

import com.example.Unitario.models.Banco;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BancoRepositoryMemoria implements BancoRepository {
    @Override
    public List<Banco> findAll() {
        return List.of();
    }

    @Override
    public Banco findByID(Long Id) {
        return null;
    }

    @Override
    public void update(Banco banco) {

    }
}