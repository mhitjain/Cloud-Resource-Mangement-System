package com.project.crms.dao;

import com.project.crms.model.Client;
import java.util.Optional;

public interface ClientDAO {
    Optional<Client> findById(Long clientId);
    void save(Client client);
}