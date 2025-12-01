package com.margarib.shopapi.mappers;

import com.margarib.shopapi.datasource.entities.Supplier;
import com.margarib.shopapi.web.dto.SupplierCreateDTO;
import com.margarib.shopapi.web.dto.SupplierDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        uses = {AddressMapper.class},
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface SupplierMapper {
    SupplierDTO toSupplierDTO(Supplier supplier);
    SupplierCreateDTO toSupplierCreateDTO(Supplier supplier);

    @Mapping(target = "products", ignore = true)
    Supplier toSupplier(SupplierDTO supplierDTO);

    @Mapping(target = "products", ignore = true)
    Supplier toSupplier(SupplierCreateDTO supplierCreateDTO);
}
