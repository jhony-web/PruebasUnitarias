package com.example.Unitario.repository;
import com.example.Unitario.models.Banco;

import java.util.List;

public interface BancoRepository {

    List<Banco> findAll();

    Banco findByID(Long Id);

    void update(Banco banco);


}
