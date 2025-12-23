package com.pictet.client_service.Client;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pictet.client_service.GlobalExceptionHandler.ClientAlreadyExistsException;
import com.pictet.client_service.GlobalExceptionHandler.UserNotFoundException;

@Service
public class ClientService {
    
    @Autowired
    private ClientRepository clientRepository;

    public Client getClientById(Long id) throws UserNotFoundException {
        Client client = clientRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
        return client;
    }

    public List<Client> getAllClients(){
        return clientRepository.findAll();
    }

    public Client createClient(ClientDTO clientDTO) throws ClientAlreadyExistsException{
        Client client = new Client();
        client.setFirstName(clientDTO.getFirstName());
        client.setLastName(clientDTO.getLastName());
        client.setEmail(clientDTO.getEmail());
        
        if(clientRepository.existsClientByEmail(client.getEmail())){
            throw new ClientAlreadyExistsException("Client already exists");
        }
        Client newClient = clientRepository.save(client);
        return newClient;
    }


}
