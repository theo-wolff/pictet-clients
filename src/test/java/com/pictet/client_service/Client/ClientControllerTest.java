package com.pictet.client_service.Client;

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;


@WebMvcTest(ClientsController.class)
public class ClientControllerTest {
    
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ClientService clientService;

    private final String url = "/clients";

    @Test
    public void shouldGetAllClients() throws Exception{
        List<Client> allClients = List.of(new Client(1L, "test", "test", "test"), new Client(2L, "test2", "test2", "test2"));
        when(clientService.getAllClients()).thenReturn(allClients);

        mockMvc.perform(get(url))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.message").value("success"))
            .andExpect(jsonPath("$.data[0].firstName").value("test"));


    }


    @Test
    public void shouldGetClient() throws Exception{

        Client client = new Client(1L, "test", "test", "test");
        when(clientService.getClientById(anyLong())).thenReturn(client);

        mockMvc.perform(get(url + "/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.message").value("success"))
            .andExpect(jsonPath("$.data.firstName").value("test"));
    }

}
