package com.mecanica.siaes.auth.external.repository.mysql;

import com.mecanica.siaes.auth.external.repository.mysql.mapping.UserRepository;
import com.mecanica.siaes.auth.ports.gateway.RDBGateway;
import com.mecanica.siaes.auth.ports.gateway.mapping.UserGateway;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class MySQLRepository implements RDBGateway {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public UserGateway getUserById(String id) {
        try {
            return this.sessionFactory.openSession()
                    .find(UserRepository.class, id);
        }
        catch (Exception e) {

        }
        finally {
            this.sessionFactory.close();
        }
        return null;
    }

}
