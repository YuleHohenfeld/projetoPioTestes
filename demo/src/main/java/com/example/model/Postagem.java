package com.example.model;

public class Postagem {
private final String texto;
private final Usuario autor;

public Postagem(String texto, Usuario autor) {
    this.texto = texto;
    this.autor = autor;
}

    public String getTexto() {
        return texto;
    }
    public Usuario getAutor() {
        return autor;
    }

    
}
