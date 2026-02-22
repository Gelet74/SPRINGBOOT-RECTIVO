package com.example.demo.controller;

import com.example.demo.model.Cliente;
import com.example.demo.model.LoginRequest;
import com.example.demo.repository.ClienteRepository;

import at.favre.lib.crypto.bcrypt.BCrypt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

    @GetMapping
    public List<Cliente> getClientes() {
        return clienteRepository.findAll();
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        List<Cliente> clientes = clienteRepository.findByUsername(loginRequest.getUsername());
        if (clientes.isEmpty()) {
            return ResponseEntity.status(401).body("Usuario no encontrado");
        }
        Cliente cliente = clientes.get(0);
        boolean passwordValida = BCrypt.verifyer()
            .verify(loginRequest.getPassword().toCharArray(), cliente.getPassword())
            .verified;
        if (!passwordValida) {
            return ResponseEntity.status(401).body("Contraseña incorrecta");
        }
        return ResponseEntity.ok(cliente);
    }
}
