package com.example.repository;

import com.example.model.Usuario;

public interface UsuarioRepository {
Usuario findByEmail(String email);
    
}
