package com.mecanica.siaes.auth.external.api.request;

import com.mecanica.siaes.auth.ports.gateway.mapping.UserGateway;

public class UserRequest implements UserGateway {

    public String id;

    @Override
    public String getId() {
        return "";
    }

    @Override
    public String getUserType() {
        return "";
    }
}
