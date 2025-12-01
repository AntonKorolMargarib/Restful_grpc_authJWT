package com.margarib.shopapi.services;

import com.margarib.shopapi.datasource.entities.Address;
import com.margarib.shopapi.datasource.entities.Client;
import com.margarib.shopapi.datasource.repositories.ClientRepository;
import com.margarib.shopapi.exeptions.ResourceNotFoundException;
import com.margarib.shopapi.mappers.ClientMapper;
import com.margarib.shopapi.web.dto.AddressDTO;
import com.margarib.shopapi.web.dto.ClientCreateDTO;
import com.margarib.shopapi.web.dto.ClientDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {
    private final ClientRepository clientRepository;
    private final AddressService addressService;
    private final ClientMapper clientMapper;


    @Override
    @Transactional
    public ClientCreateDTO createClient(ClientCreateDTO clientCreateDTO) {
        Client client = clientMapper.toClientCreate(clientCreateDTO);
        client.setAddress(addressService.createAddress(clientCreateDTO.getAddress()));

        Client savedClient = clientRepository.save(client);
        return  clientMapper.toClientCreateDTO(savedClient);
    }

    @Override
    @Transactional
    public ClientDTO updateClientAddress(Integer clientId, AddressDTO addressDTO) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with id" + clientId));

        Address updateAddress;
        if (client.getAddress().getId() != null) {
            updateAddress = addressService.updateAddress(addressDTO);
        } else {
            updateAddress = addressService.createAddress(addressDTO);
        }

        client.setAddress(updateAddress);
        clientRepository.save(client);

        return clientMapper.toClientDTO(client);
    }

    @Override
    @Transactional(readOnly = true)
    public ClientDTO getClientById(Integer id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with id" + id));
        return clientMapper.toClientDTO(client);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientDTO> getAllClients(Integer limit, Integer offset) {
        Pageable pageable = PageRequest.of(offset == null ? 0 : offset, limit == null ? Integer.MAX_VALUE : limit);
        Page<Client> clients = clientRepository.findAll(pageable);
        return clients.stream()
                .map(clientMapper::toClientDTO)
                .collect(Collectors.toList()); // .collect(Collectors...) используется для совместимости с java до 16, не выбрасывает nullPointerException, работает с другими коллекторами, изменяемый список
    }

    @Override
    @Transactional
    public List<ClientDTO> getClientsByNameAndSurname(String name, String surname) {
        return clientRepository.findByClientNameAndClientSurname(name, surname).stream()
                .map(clientMapper::toClientDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteClient(Integer id) {
        if (!clientRepository.existsById(id)) {
            throw new ResourceNotFoundException("Client not found with id" + id);
        }
        clientRepository.deleteById(id);
    }
}
