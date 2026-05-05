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
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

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

    @PostMapping("/registro")
    public ResponseEntity<?> registro(@RequestBody Cliente nuevoCliente) {
        List<Cliente> existentes = clienteRepository.findByUsername(nuevoCliente.getUsername());
        if (!existentes.isEmpty()) {
            return ResponseEntity.status(409).body("El username ya está en uso");
        }
        String passwordHasheada = BCrypt.withDefaults()
            .hashToString(12, nuevoCliente.getPassword().toCharArray());
        nuevoCliente.setPassword(passwordHasheada);
        nuevoCliente.setNumPedido(0);
        nuevoCliente.setNumFactura(0);
        clienteRepository.save(nuevoCliente);
        return ResponseEntity.ok(nuevoCliente);
    }

    @PutMapping("/recuperar")
    public ResponseEntity<?> recuperarPassword(
            @RequestParam String dni,
            @RequestParam String nuevaPassword) {
        List<Cliente> clientes = clienteRepository.findByDni(dni);
        if (clientes.isEmpty()) {
            return ResponseEntity.status(404).body("DNI no encontrado");
        }
        Cliente cliente = clientes.get(0);
        String passwordHasheada = BCrypt.withDefaults()
            .hashToString(12, nuevaPassword.toCharArray());
        cliente.setPassword(passwordHasheada);
        clienteRepository.save(cliente);
        return ResponseEntity.ok().build();
    }
}