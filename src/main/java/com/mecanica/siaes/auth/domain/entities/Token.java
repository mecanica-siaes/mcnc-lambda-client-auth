package com.mecanica.siaes.auth.domain.entities;


public class Token {

    private final String jwt;

    public Token(String jwt) {
        this.jwt = jwt;
    }

    public String getToken() {
        return jwt;
    }
}
