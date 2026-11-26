package com.mecanica.siaes.auth.domain.entities;


import com.mecanica.siaes.auth.ports.gateway.mapping.UserGateway;

public class User implements UserGateway {

    private final CPF cpf;
    private final String userType;

    public User(CPF cpf, String userType) {
        this.cpf = cpf;
        this.userType = userType;
    }

    @Override
    public String getId() {
        return cpf.cpf();
    }

    @Override
    public String getUserType() {
        return userType;
    }

}
