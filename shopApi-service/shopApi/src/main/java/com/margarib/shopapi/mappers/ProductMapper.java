package com.margarib.shopapi.mappers;

import com.margarib.shopapi.datasource.entities.Product;
import com.margarib.shopapi.web.dto.ProductCreateDTO;
import com.margarib.shopapi.web.dto.ProductDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ProductMapper {
    @Mapping(target = "supplierId", source = "supplier.id")
    ProductDTO toProductDTO(Product product);

    @Mapping(target = "supplierId", source = "supplier.id")
    ProductCreateDTO toProductCreateDTO(Product product);

    @Mapping(target = "supplier", ignore = true)
    @Mapping(target = "image", ignore = true)
    Product toProduct(ProductCreateDTO productCreateDTO);
}
