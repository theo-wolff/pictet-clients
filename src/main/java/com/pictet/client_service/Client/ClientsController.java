package com.pictet.client_service.Client;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.pictet.client_service.ApiResponse.ApiResponse;
import com.pictet.client_service.GlobalExceptionHandler.ClientAlreadyExistsException;
import com.pictet.client_service.GlobalExceptionHandler.UserNotFoundException;

@Controller
public class ClientsController {

    @Autowired
    private ClientService clientService;

    @GetMapping("/clients/{id}")
    public ResponseEntity<ApiResponse<Client>> getClient(@PathVariable Long id) throws UserNotFoundException{
        Client client = clientService.getClientById(id);
        return new ResponseEntity<>(new ApiResponse<>("success", client), HttpStatus.OK);
    }

    @GetMapping("/clients")
    public ResponseEntity<ApiResponse<List<Client>>> getAllClient(){
        return new ResponseEntity<>(new ApiResponse<>("success", clientService.getAllClients()), HttpStatus.OK);
    }

    @PostMapping("/clients")
    public ResponseEntity<ApiResponse<Client>> createClient(@RequestBody ClientDTO clientDTO) throws ClientAlreadyExistsException{
        Client newCli = clientService.createClient(clientDTO);
        return new ResponseEntity<>(new ApiResponse<>("success", newCli), HttpStatus.CREATED);
    }
    
}
