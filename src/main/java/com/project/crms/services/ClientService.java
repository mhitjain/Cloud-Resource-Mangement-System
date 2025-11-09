package com.project.crms.services;

import com.project.crms.model.Client;

public interface ClientService {

    Client findById(Long clientId);
    void save(Client client);

    
}