package com.example.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.exception.AuthException;
import com.example.model.Usuario;
import com.example.repository.UsuarioRepository;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {

    @Mock
    private UsuarioRepository repositoryFalso;

    @InjectMocks
    private AuthService authService;

    @Test
    void teste01_ValidarLoginComCredenciaisCorretas() {
        String email = "usuario@teste.com";
        String senha = "senha123";
        Usuario usuarioDoBanco = new Usuario(email, senha, "Yule");

        when(repositoryFalso.findByEmail(email)).thenReturn(usuarioDoBanco);

        String tokenResultado = authService.login(email, senha);

        assertNotNull(tokenResultado);
        assertEquals("TOKEN_GERADO_COM_SUCESSO", tokenResultado);
    }

    @Test
    void teste02_ValidarFalhaDeLoginComCredenciaisErradas() {

        String email = "usuario@teste.com";
        String senhaCorreta = "senha123";
        String senhaErradaQueOUsuarioDigitou = "senhaErrada999";
        Usuario usuarioDoBanco = new Usuario(email, senhaCorreta, "João Victor");

        when(repositoryFalso.findByEmail(email)).thenReturn(usuarioDoBanco);

        AuthException excecao = assertThrows(AuthException.class, () -> {
            authService.login(email, senhaErradaQueOUsuarioDigitou);
        });

        assertEquals("E-mail ou senha inválidos.", excecao.getMessage());
    }

    @Test
    void teste05_ValidarFluxoDeLogout() {
        String tokenValido = "TOKEN_GERADO_COM_SUCESSO";
        boolean resultado = authService.logout(tokenValido);
        assertTrue(resultado);
    }
}