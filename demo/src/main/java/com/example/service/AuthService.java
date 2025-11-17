package com.example.service;

import com.example.exception.AuthException;
import com.example.model.Usuario;
import com.example.repository.UsuarioRepository;

public class AuthService {

private final UsuarioRepository repository;

public AuthService(UsuarioRepository repository) {
 this.repository = repository;
 }

 public String login(String email, String senha) {
 Usuario usuario = repository.findByEmail(email);

if (usuario != null && usuario.getSenha().equals(senha)) {
    return "TOKEN_GERADO_COM_SUCESSO";
 } else {
 throw new AuthException("E-mail ou senha inválidos.");
 }
}
    
public boolean logout(String token) {
 if (token != null) {
return true;
 }
return false;
 }
}