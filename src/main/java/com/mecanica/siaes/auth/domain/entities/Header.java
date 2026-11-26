package com.mecanica.siaes.auth.domain.entities;

import java.util.HashMap;
import java.util.Map;

public class Header {

    private final String algorithm;
    private final String typ;

    public Header(String algorithm, String typ){
        this.algorithm = algorithm;
        this.typ = typ;
    }

    @Override
    public String toString() {
        return "Header{" +
                "algorithm='" + algorithm + '\'' +
                ", typ='" + typ + '\'' +
                '}';
    }

    public Map<String, Object> toMap(){
        Map<String, Object> headerMap = new HashMap<>();
        headerMap.put("alg", this.algorithm);
        headerMap.put("typ", this.typ);
        return headerMap;
    }
}
