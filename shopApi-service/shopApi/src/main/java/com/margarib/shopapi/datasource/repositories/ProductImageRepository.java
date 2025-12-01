package com.margarib.shopapi.datasource.repositories;

import com.margarib.shopapi.datasource.entities.ProductImage;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProductImageRepository extends CrudRepository<ProductImage, UUID> {
    Optional<ProductImage> findByProductId(Integer productId);
}
