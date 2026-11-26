package com.mecanica.siaes.auth.domain.implementation;

import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.JWT;
import com.auth0.jwt.exceptions.JWTCreationException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.time.Instant;

import com.mecanica.siaes.auth.domain.entities.*;
import com.mecanica.siaes.auth.ports.gateway.RDBGateway;
import com.mecanica.siaes.auth.ports.gateway.mapping.UserGateway;


public class TokenImpl {

    private static String expirationTime;

    public static Token generateToken(RDBGateway rdb, String id, RSAPrivateKey rsaPrivateKey, RSAPublicKey rsaPublicKey){
        try {
//            rdb.setUp();
            UserGateway userExists = rdb.getUserById(id);
            CPF userCpf = new CPF(userExists.getId());
            User user = new User(userCpf, userExists.getUserType());

            Algorithm algorithm = Algorithm.RSA256(rsaPublicKey, rsaPrivateKey);
            Payload payload = new Payload(userCpf.cpf(), user.getUserType());

            String jwtToken = JWT.create()
                    .withPayload(payload.toMap())
                    .withIssuer("mecanica-siaes")
                    .withIssuedAt(Instant.now())
                    .withExpiresAt(Instant.now())
                    .sign(algorithm);
            return new Token(jwtToken);
        } catch (JWTCreationException exception){
            // Invalid Signing configuration / Couldn't convert Claims.
            throw new JWTCreationException("Erro ao tentar criar a jwt", exception.getCause());
        }
    }

}

