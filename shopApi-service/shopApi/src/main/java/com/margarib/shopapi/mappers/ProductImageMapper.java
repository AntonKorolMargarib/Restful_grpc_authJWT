package com.margarib.shopapi.mappers;

import com.margarib.shopapi.datasource.entities.ProductImage;
import com.margarib.shopapi.web.dto.ProductImageCreateDTO;
import com.margarib.shopapi.web.dto.ProductImageDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ProductImageMapper {
    @Mapping(target = "id", expression = "java(image.getId() != null ? image.getId().toString() : null)")
    @Mapping(target = "productId", source = "product.id")
    ProductImageDTO toImageDTO(ProductImage image);

    @Mapping(target = "productId", source = "product.id")
    ProductImageCreateDTO toImageCreateDTO(ProductImage image);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "product", ignore = true)
    ProductImage toImage(ProductImageDTO imageDTO);
}
