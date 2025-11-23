package com.jociele.desafio3.controller;

import com.jociele.desafio3.model.Usuario;
import com.jociele.desafio3.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @PostMapping("/registrar")
    public ResponseEntity<Map<String, String>> registrar(@Valid @RequestBody Usuario usuario) {
        Map<String, String> response = new HashMap<>();
        
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            response.put("message", "Email já está em uso");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        usuarioRepository.save(usuario);
        
        response.put("message", "Usuário registrado com sucesso");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping("/teste")
    public ResponseEntity<Map<String, String>> teste() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Endpoint de autenticação funcionando");
        return ResponseEntity.ok(response);
    }
}

