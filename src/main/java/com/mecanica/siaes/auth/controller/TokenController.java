package com.mecanica.siaes.auth.controller;

import com.mecanica.siaes.auth.domain.entities.CPF;
import com.mecanica.siaes.auth.ports.gateway.RDBGateway;
import com.mecanica.siaes.auth.domain.implementation.TokenImpl;
import org.springframework.stereotype.Component;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;


@Component
public class TokenController {

    public static String tokenGenerate(RDBGateway rdbGateway, CPF id) throws NoSuchAlgorithmException {
        KeyPairGenerator kpGen = KeyPairGenerator.getInstance("RSA");
        KeyPair keyPair = kpGen.generateKeyPair();
        RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();
        RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();

        return TokenImpl.generateToken(rdbGateway,
                id.cpf(),
                privateKey,
                publicKey).getToken();
    }
}
