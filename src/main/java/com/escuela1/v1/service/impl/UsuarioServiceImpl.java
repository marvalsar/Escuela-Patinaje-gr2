package com.escuela1.v1.service.impl;

import com.escuela1.v1.model.Rol;
import com.escuela1.v1.model.Usuario;
import com.escuela1.v1.repository.UsuarioRepository;
import com.escuela1.v1.service.UsuarioService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public Usuario registrarAspirante(Usuario usuario) {
        try {
            if (usuarioRepository.findByCorreo(usuario.getCorreo()).isPresent()) {
                throw new RuntimeException("El correo ya está registrado");
            }
            
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
            usuario.setRol(Rol.ALUMNO); // Generación automática de cuenta con rol de "Alumno"
            usuario.setIsActive(true);
            
            return usuarioRepository.save(usuario);
        } catch (Exception e) {
            throw new RuntimeException("Error al registrar aspirante: " + e.getMessage());
        }
    }

    @Override
    public Usuario buscarPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con el correo: " + correo));
    }
}
