package com.margarib.shopapi.services;


import com.margarib.shopapi.datasource.entities.Address;
import com.margarib.shopapi.web.dto.AddressDTO;

public interface AddressService {

    Address createAddress(AddressDTO addressDTO);
    Address updateAddress(AddressDTO addressDTO);
    AddressDTO getAddressById(Integer id);
    void deleteAddressById(Integer id);
}
