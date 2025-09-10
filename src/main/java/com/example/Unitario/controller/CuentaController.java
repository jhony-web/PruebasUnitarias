package com.example.Unitario.controller;

import com.example.Unitario.models.Cuenta;
import com.example.Unitario.service.CuentaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/cuentas")
public class CuentaController {

    private final CuentaService cuentaService;

    public CuentaController(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cuenta> obtenerCuenta(@PathVariable Long id){

        Optional<Cuenta> cuenta = this.cuentaService.findById(id);

        return cuenta.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


}
