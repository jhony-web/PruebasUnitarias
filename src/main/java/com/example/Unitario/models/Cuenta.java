package com.example.Unitario.models;

import java.math.BigDecimal;

public class Cuenta {

    private Long Id;
    private String nombre;
    private BigDecimal saldo;

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public Cuenta(Long id, String nombre, BigDecimal saldo) {
        Id = id;
        this.nombre = nombre;
        this.saldo = saldo;
    }
    public Cuenta() {
    }


}
