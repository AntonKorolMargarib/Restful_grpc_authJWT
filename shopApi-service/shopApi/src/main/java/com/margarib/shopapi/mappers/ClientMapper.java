package com.margarib.shopapi.mappers;

import com.margarib.shopapi.datasource.entities.Client;
import com.margarib.shopapi.web.dto.ClientCreateDTO;
import com.margarib.shopapi.web.dto.ClientDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        uses = {AddressMapper.class},
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ClientMapper {
//    @Mapping(target = "registrationDate", expression = "java(client.getRegistrationDate().toString())")
    ClientDTO toClientDTO(Client client);
    ClientCreateDTO toClientCreateDTO(Client client);

//    @Mapping(target = "registrationDate", ignore = true)
    Client toClient(ClientDTO clientDTO);
    Client toClientCreate(ClientCreateDTO clientCreateDTO);
}
