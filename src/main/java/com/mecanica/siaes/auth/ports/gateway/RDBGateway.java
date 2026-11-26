package com.mecanica.siaes.auth.ports.gateway;

import com.mecanica.siaes.auth.ports.gateway.mapping.UserGateway;

public interface RDBGateway {

//    void setUp();

    UserGateway getUserById(String cpf);
}
