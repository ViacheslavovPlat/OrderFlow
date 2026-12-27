package dev.platon.orderflow.services;

import dev.platon.orderflow.models.Client;
import dev.platon.orderflow.repositories.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClientService {
    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client findClientById(Integer id){
        return this.clientRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Couldn't find client"));
    }
}
