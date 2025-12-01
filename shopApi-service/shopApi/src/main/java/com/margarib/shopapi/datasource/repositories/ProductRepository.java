package com.margarib.shopapi.datasource.repositories;

import com.margarib.shopapi.datasource.entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface ProductRepository extends CrudRepository<Product, Integer> {
    @Modifying
    @Query("UPDATE Product p SET p.availableStock = p.availableStock - :amount WHERE p.id = :productId")
    void decreaseStock(@Param("productId") Integer productId, @Param("amount") Integer amount);

    Page<Product> findAll(Pageable pageable);
}
