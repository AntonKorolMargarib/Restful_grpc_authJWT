package com.margarib.shopapi.services;

import com.margarib.shopapi.web.dto.AddressDTO;
import com.margarib.shopapi.web.dto.SupplierCreateDTO;
import com.margarib.shopapi.web.dto.SupplierDTO;

import java.util.List;

public interface SupplierService {
    SupplierCreateDTO createSupplier(SupplierCreateDTO supplierCreateDTO);
    SupplierDTO updateSupplierAddress(Integer supplierId, AddressDTO addressDTO);
    SupplierDTO getSupplierById(Integer supplierId);
    List<SupplierDTO> getAllSuppliers(Integer limit, Integer offset);
    void deleteSupplier(Integer supplierId);
}
