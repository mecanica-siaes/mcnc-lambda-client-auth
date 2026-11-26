package com.mecanica.siaes.auth.domain.entities;

import java.util.HashMap;
import java.util.Map;

public class Payload {

    private final String sub;
    private final String role;

    public Payload(String sub, String role) {
        this.sub = sub;
        this.role = role;
    }

    public Map<String, Object> toMap() {
        Map<String, Object> mapPayload = new HashMap<>();
        mapPayload.put("sub", this.sub);
        mapPayload.put("role", this.role);
        return mapPayload;
    }
}
