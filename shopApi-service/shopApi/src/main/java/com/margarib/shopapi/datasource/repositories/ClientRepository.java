package com.margarib.shopapi.datasource.repositories;

import com.margarib.shopapi.datasource.entities.Client;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientRepository extends CrudRepository<Client, Integer> {
    List<Client> findByClientNameAndClientSurname(String clientName, String clientSurname);

    Page<Client> findAll(Pageable pageable);
}
