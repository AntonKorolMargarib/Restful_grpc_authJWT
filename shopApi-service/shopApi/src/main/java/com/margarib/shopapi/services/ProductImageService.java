package com.margarib.shopapi.services;

import com.margarib.shopapi.web.dto.ProductImageCreateDTO;
import com.margarib.shopapi.web.dto.ProductImageDTO;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ProductImageService {
    ProductImageCreateDTO uploadProductImage(Integer productId, MultipartFile file) throws IOException;
    ProductImageDTO getImageById(String id);
    ProductImageDTO getImageByProductId(Integer productId);
    ProductImageDTO updateImage(String id, MultipartFile file) throws IOException;
    void deleteImage(String id);
}
