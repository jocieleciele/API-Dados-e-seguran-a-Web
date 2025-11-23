package com.jociele.desafio3.config;

import com.jociele.desafio3.model.Role;
import com.jociele.desafio3.model.Usuario;
import com.jociele.desafio3.repository.RoleRepository;
import com.jociele.desafio3.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // Criar roles se não existirem
        criarRoles();
        
        // Criar usuário admin se não existir
        criarUsuarioAdmin();
    }
    
    private void criarRoles() {
        if (!roleRepository.existsByNome("ADMIN")) {
            Role adminRole = new Role("ADMIN");
            roleRepository.save(adminRole);
            System.out.println("Role ADMIN criada com sucesso");
        }
        
        if (!roleRepository.existsByNome("FUNCIONARIO")) {
            Role funcionarioRole = new Role("FUNCIONARIO");
            roleRepository.save(funcionarioRole);
            System.out.println("Role FUNCIONARIO criada com sucesso");
        }
        
        if (!roleRepository.existsByNome("CLIENTE")) {
            Role clienteRole = new Role("CLIENTE");
            roleRepository.save(clienteRole);
            System.out.println("Role CLIENTE criada com sucesso");
        }
    }
    
    private void criarUsuarioAdmin() {
        if (!usuarioRepository.existsByEmail("admin@agencia.com")) {
            Usuario admin = new Usuario();
            admin.setNome("Administrador");
            admin.setEmail("admin@agencia.com");
            admin.setSenha(passwordEncoder.encode("admin123"));
            admin.setAtivo(true);
            
            Set<Role> roles = new HashSet<>();
            roleRepository.findByNome("ADMIN").ifPresent(roles::add);
            admin.setRoles(roles);
            
            usuarioRepository.save(admin);
            System.out.println("Usuário admin criado com sucesso");
            System.out.println("Email: admin@agencia.com");
            System.out.println("Senha: admin123");
        }
    }
}

