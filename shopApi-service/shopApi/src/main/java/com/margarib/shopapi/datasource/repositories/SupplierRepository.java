package com.margarib.shopapi.datasource.repositories;

import com.margarib.shopapi.datasource.entities.Supplier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface SupplierRepository extends CrudRepository<Supplier, Integer> {

    Page<Supplier> findAll(Pageable pageable);
}
