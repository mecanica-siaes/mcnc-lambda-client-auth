package com.mecanica.siaes.auth.external.repository.mysql.mapping;


import com.mecanica.siaes.auth.ports.gateway.mapping.UserGateway;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.springframework.stereotype.Repository;

import java.util.Date;


@Repository
@Table(name="User")
public class UserRepository implements UserGateway {

    @Id
    private String userId ;
    private String userType;
    private String login;
    private String password;
    private Integer user_modification_id;
    private Boolean flag_active;
    private Date insertion_date;
    private Date modification_date;

    public UserRepository() {

    }

    @Override
    public String getId() {
        return this.userId;
    }

    @Override
    public String getUserType() {
        return this.userType;
    }
}
