package com.escuela1.v1.service;

import com.escuela1.v1.model.Usuario;

public interface UsuarioService {
    Usuario registrarAspirante(Usuario usuario);
    Usuario buscarPorCorreo(String correo);
}
