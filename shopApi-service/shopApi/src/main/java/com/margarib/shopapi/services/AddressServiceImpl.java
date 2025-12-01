package com.margarib.shopapi.services;

import com.margarib.shopapi.datasource.entities.Address;
import com.margarib.shopapi.datasource.repositories.AddressRepository;
import com.margarib.shopapi.exeptions.ResourceNotFoundException;
import com.margarib.shopapi.mappers.AddressMapper;
import com.margarib.shopapi.web.dto.AddressDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {
    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;

    @Override
    @Transactional
    public Address createAddress(AddressDTO addressDTO) {
        Address address = addressMapper.toAddress(addressDTO);
        Address savedAddress = addressRepository.save(address);
        return savedAddress;
    }

    @Override
    @Transactional(readOnly = true)
    public AddressDTO getAddressById(Integer id) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found with id " + id));
        return addressMapper.toAddressDTO(address);
    }

    @Override
    @Transactional
    public Address updateAddress(AddressDTO addressDTO) {
//        Address address  = addressRepository.findById(addressDTO.getId())
//                .orElseThrow(() -> new ResourceNotFoundException("Address not found with id " + addressDTO.getId()));
        Address newAddress;
        if (addressRepository.existsById(addressDTO.getId())) {
            newAddress = addressRepository.findById(addressDTO.getId()).get();
            addressMapper.updateEntityFromDTO(addressDTO, newAddress);
            addressRepository.save(newAddress);
        } else {
            newAddress =  createAddress(addressDTO);
        }
        return newAddress;
    }

    @Override
    @Transactional
    public void deleteAddressById(Integer id) {
        if (!addressRepository.existsById(id)) {
            throw new ResourceNotFoundException("Address not found with id " + id);
        }
        addressRepository.deleteById(id);
    }
}
