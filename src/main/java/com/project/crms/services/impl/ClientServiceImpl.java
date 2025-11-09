package com.project.crms.services.impl;

import com.project.crms.dao.ClientDAO;
import com.project.crms.model.Client;
import com.project.crms.services.ClientService;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClientServiceImpl implements ClientService {

    @Autowired
    private ClientDAO clientDAO;

    @Override
    public Client findById(Long clientId) {
        return clientDAO.findById(clientId).orElse(null);
    }

    @Override
    @Transactional
    public void save(Client client) {
        clientDAO.save(client);
    }
}