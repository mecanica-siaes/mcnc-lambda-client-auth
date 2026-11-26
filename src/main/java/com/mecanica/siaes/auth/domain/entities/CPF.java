package com.mecanica.siaes.auth.domain.entities;

import org.jspecify.annotations.NonNull;


public record CPF(@org.hibernate.validator.constraints.br.CPF String cpf) {

    public CPF(@NonNull String cpf) {
        this.cpf = cpf;
    }

    @Override
    public @NonNull String cpf() {
        return cpf;
    }

}
