package com.example.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.exception.PostagemException;
import com.example.model.Postagem;
import com.example.model.Usuario;
import com.example.repository.PostagemRepository;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class PostagemServiceTest {

    @Mock
    private PostagemRepository repositoryFalso;

    @Mock
    private Usuario autorMock;

    @InjectMocks
    private PostagemService postagemService;

    @Test
    void teste03_ValidarCriacaoDePostagemComTextoValido() {

        String texto = "Este é um teste de postagem.";
        Postagem postagemSalva = new Postagem(texto, autorMock);

        when(repositoryFalso.salvar(any(Postagem.class)))
                .thenReturn(postagemSalva);
        Postagem postagemCriada = postagemService.criarPostagem(texto, autorMock);
        assertNotNull(postagemCriada);
        assertEquals(texto, postagemCriada.getTexto());

        verify(repositoryFalso, times(1)).salvar(any(Postagem.class));
    }

    @Test
    void teste04_ValidarBloqueioDePostagemAcimaDoLimite() {

        String textoLongo = "a".repeat(281);
        PostagemException excecao = assertThrows(PostagemException.class, () -> {
            postagemService.criarPostagem(textoLongo, autorMock);
        });
        assertEquals("A postagem excedeu o limite de 280 caracteres.", excecao.getMessage());

        verify(repositoryFalso, never()).salvar(any(Postagem.class));
    }
}