package com.margarib.shopapi.mappers;

import com.margarib.shopapi.datasource.entities.Address;
import com.margarib.shopapi.web.dto.AddressDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface AddressMapper {
    AddressDTO toAddressDTO(Address address);

    @Mapping(target = "id", ignore = true)
    Address toAddress(AddressDTO addressDTO);
    void updateEntityFromDTO(AddressDTO addressDTO, @MappingTarget Address address);
}