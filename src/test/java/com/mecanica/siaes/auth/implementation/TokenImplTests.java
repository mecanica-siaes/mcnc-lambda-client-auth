package com.mecanica.siaes.auth.implementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import com.mecanica.siaes.auth.domain.entities.Header;
import com.mecanica.siaes.auth.domain.entities.Payload;
import com.mecanica.siaes.auth.domain.implementation.TokenImpl;
import org.junit.jupiter.api.Test;

import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

public class TokenImplTests {

    private final Header h = new Header("RSA", "X");
    private final Payload p = new Payload("test", "user", "asdfasdf", "100000000");
    private RSAPrivateKey rsaPrivateKey;
    private RSAPublicKey rsaPublicKey;

    @

    @Test
    void generateTokenTest() {
        String token = TokenImpl.generateToken(h, p, rsaPrivateKey, rsaPublicKey);
        assertEquals("test", token);
    }

    @Test
    void generateTokenNullTest(){
        fail("Não pode ser nulo o token!");
    }

}
