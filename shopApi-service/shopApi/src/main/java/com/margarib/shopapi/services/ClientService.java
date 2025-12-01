package com.margarib.shopapi.services;

import com.margarib.shopapi.web.dto.AddressDTO;
import com.margarib.shopapi.web.dto.ClientCreateDTO;
import com.margarib.shopapi.web.dto.ClientDTO;

import java.util.List;

public interface ClientService {

    ClientCreateDTO createClient(ClientCreateDTO clientDTO);
    ClientDTO updateClientAddress(Integer clientId, AddressDTO addressDTO);
    ClientDTO getClientById(Integer id);
    List<ClientDTO> getAllClients(Integer limit, Integer offset);
    List<ClientDTO> getClientsByNameAndSurname(String name, String surname);
    void deleteClient(Integer id);
}
