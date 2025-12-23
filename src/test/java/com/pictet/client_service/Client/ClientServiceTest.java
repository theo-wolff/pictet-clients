package com.pictet.client_service.Client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.Mockito.verify;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.pictet.client_service.GlobalExceptionHandler.ClientAlreadyExistsException;
import com.pictet.client_service.GlobalExceptionHandler.UserNotFoundException;

@ExtendWith(SpringExtension.class)
@SpringBootTest
public class ClientServiceTest {
    

    @MockitoBean
    private ClientRepository repo;


    @Autowired
    private ClientService service;

    @Test
    public void shouldGetAllClients(){
        List<Client> mockAllCLient = List.of(new Client(1L, "test", "test", "test"), new Client(2L, "test", "test", "test"));
        when(repo.findAll()).thenReturn(mockAllCLient);

        List<Client> allClients = service.getAllClients();

        assertTrue(allClients.get(0).equals(allClients.get(0)));
        assertTrue(allClients.get(1).equals(allClients.get(1)));
    }

    @Test
    public void shouldGetClient() throws UserNotFoundException{
        Client cli = new Client(1L, "test", "test", "test");

        when(repo.findById(1L)).thenReturn(Optional.of(cli));

        Client newCli = service.getClientById(1L);

        assertEquals(cli, newCli);
    }

    @Test
    public void shouldThrowUserNotFoundExceptionWhenClientDoesNotExist() throws UserNotFoundException{
        when(repo.findById(1L)).thenReturn(Optional.empty());
        UserNotFoundException exception = assertThrows(
                UserNotFoundException.class,
                () -> service.getClientById(1L)
        );

        assertEquals("User not found", exception.getMessage());
    }

    @Test
    public void shouldCreateClient() throws ClientAlreadyExistsException {
        Client client = new Client(1L, "test", "test", "test");
        when(repo.save(any(Client.class))).thenReturn(client);


        ClientDTO clientDTO = new ClientDTO("test", "test", "test");
        Client newClient = service.createClient(clientDTO);

        verify(repo, times(1)).save(any(Client.class));
        assertEquals(client.getFirstName(), newClient.getFirstName());
        assertEquals(client.getLastName(), newClient.getLastName());
        assertEquals(client.getEmail(), newClient.getEmail());
    }

    @Test
    public void shouldThrowClientAlreadyExistsWhenClientIsALreadyCreated() throws ClientAlreadyExistsException{
        ClientDTO clientDTO = new ClientDTO("test", "test", "test");
        when(repo.existsClientByEmail(anyString())).thenReturn(true);

        ClientAlreadyExistsException ex = assertThrows(ClientAlreadyExistsException.class, () -> service.createClient(clientDTO));

        assertEquals("Client already exists", ex.getMessage());
    }





}
