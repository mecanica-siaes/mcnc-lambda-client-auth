package com.mecanica.siaes.auth.external.api;

import com.mecanica.siaes.auth.controller.TokenController;
import com.mecanica.siaes.auth.domain.entities.CPF;
import com.mecanica.siaes.auth.external.repository.mysql.MySQLRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import java.security.*;

@RestController
public class TokenAPI {

    @Autowired
    private MySQLRepository rdbGateway;

    @PostMapping("/auth")
    public String auth(@RequestHeader CPF cpf) throws NoSuchAlgorithmException {
        return TokenController.tokenGenerate(rdbGateway, cpf);
    }

}

