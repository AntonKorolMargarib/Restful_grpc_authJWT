package com.margarib.shopapi.services;

import com.margarib.shopapi.web.dto.ProductCreateDTO;
import com.margarib.shopapi.web.dto.ProductDTO;

import java.util.List;

public interface ProductService {

    ProductCreateDTO createProduct(ProductCreateDTO productCreateDTO);
    ProductDTO getProductById(Integer productId);
    List<ProductDTO> getAllProducts(Integer limit, Integer offset);
    void decreaseStock(Integer productId, Integer amount);
    void deleteProduct(Integer productId);
}
