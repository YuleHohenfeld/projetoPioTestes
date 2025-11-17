package com.example.service;

import com.example.exception.PostagemException;
import com.example.model.Postagem;
import com.example.model.Usuario;
import com.example.repository.PostagemRepository;

public class PostagemService {

    private final PostagemRepository repository;
    private final int MAX_CARACTERES = 280;

    public PostagemService(PostagemRepository repository) {
        this.repository = repository;
    }

    public Postagem criarPostagem(String texto, Usuario autor) {
        if (texto == null || texto.isBlank()) {
            throw new PostagemException("A postagem não pode estar vazia.");
        }
        
        if (texto.length() > MAX_CARACTERES) {
            throw new PostagemException("A postagem excedeu o limite de 280 caracteres.");
        }
        
        Postagem novaPostagem = new Postagem(texto, autor);
        return repository.salvar(novaPostagem);
    }
}
