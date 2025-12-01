package com.margarib.shopapi.services;

import com.margarib.shopapi.datasource.entities.Address;
import com.margarib.shopapi.datasource.entities.Supplier;
import com.margarib.shopapi.datasource.repositories.SupplierRepository;
import com.margarib.shopapi.exeptions.ResourceNotFoundException;
import com.margarib.shopapi.mappers.AddressMapper;
import com.margarib.shopapi.mappers.SupplierMapper;
import com.margarib.shopapi.web.dto.AddressDTO;
import com.margarib.shopapi.web.dto.SupplierCreateDTO;
import com.margarib.shopapi.web.dto.SupplierDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SupplierServiceImpl implements SupplierService {
    private final SupplierRepository supplierRepository;
    private final AddressService addressService;
    private final SupplierMapper supplierMapper;
    private final AddressMapper addressMapper;

    @Override
    @Transactional
    public SupplierCreateDTO createSupplier(SupplierCreateDTO supplierCreateDTO) {
        Supplier supplier = supplierMapper.toSupplier(supplierCreateDTO);
        supplier.setAddress(addressService.createAddress(supplierCreateDTO.getAddress()));

        Supplier savedSupplier = supplierRepository.save(supplier);
        return supplierMapper.toSupplierCreateDTO(savedSupplier);
    }

    @Override
    @Transactional
    public SupplierDTO updateSupplierAddress(Integer supplierId, AddressDTO addressDTO) {
        Supplier supplier = supplierRepository.findById(supplierId)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id " + supplierId));

        Address updateAddress;
        if (supplier.getAddress().getId() != null) {
            updateAddress = addressService.updateAddress(addressDTO);
        } else {
            updateAddress = addressService.createAddress(addressDTO);
        }

        supplier.setAddress(updateAddress);
        supplierRepository.save(supplier);

        return supplierMapper.toSupplierDTO(supplier);
    }

    @Override
    @Transactional(readOnly = true)
    public SupplierDTO getSupplierById(Integer supplierId) {
        Supplier supplier = supplierRepository.findById(supplierId)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id " + supplierId));

        return supplierMapper.toSupplierDTO(supplier);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SupplierDTO> getAllSuppliers(Integer limit, Integer offset) {
        Pageable pageable = PageRequest.of(offset == null ? 0 : offset, limit == null ? Integer.MAX_VALUE : limit);
        Page<Supplier> suppliers = supplierRepository.findAll(pageable);
        return suppliers.stream()
                .map(supplierMapper::toSupplierDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteSupplier(Integer supplierId) {
        if (!supplierRepository.existsById(supplierId)) {
            throw new ResourceNotFoundException("Supplier not found with id " + supplierId);
        }
        supplierRepository.deleteById(supplierId);
    }
}
