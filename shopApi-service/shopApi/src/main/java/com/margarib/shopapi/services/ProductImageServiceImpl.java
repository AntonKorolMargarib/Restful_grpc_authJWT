package com.margarib.shopapi.services;

import com.margarib.shopapi.datasource.entities.Product;
import com.margarib.shopapi.datasource.entities.ProductImage;
import com.margarib.shopapi.datasource.repositories.ProductImageRepository;
import com.margarib.shopapi.datasource.repositories.ProductRepository;
import com.margarib.shopapi.exeptions.ResourceNotFoundException;
import com.margarib.shopapi.mappers.ProductImageMapper;
import com.margarib.shopapi.web.dto.ProductImageCreateDTO;
import com.margarib.shopapi.web.dto.ProductImageDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductImageServiceImpl implements ProductImageService {
    private final ProductImageRepository productImageRepository;
    private final ProductRepository productRepository;
    private final ProductImageMapper productImageMapper;

    @Override
    @Transactional
    public ProductImageCreateDTO uploadProductImage(Integer productId, MultipartFile file) throws IOException {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));

        productImageRepository.findByProductId(productId).ifPresent(productImageRepository::delete); //удаляем картинку, если есть у продукта

        ProductImage image = new ProductImage();
        image.setImage(file.getBytes());
        image.setProduct(product);

        ProductImage savedImage = productImageRepository.save(image);

        product.setImage(savedImage);
        productRepository.save(product);

        return productImageMapper.toImageCreateDTO(savedImage);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductImageDTO getImageById(String id) {
        ProductImage image = productImageRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new ResourceNotFoundException("Image not found with id: " + id));
        return productImageMapper.toImageDTO(image);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductImageDTO getImageByProductId(Integer productId) {
        ProductImage image = productImageRepository.findByProductId(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Image not found with id: " + productId));

        return productImageMapper.toImageDTO(image);
    }

    @Override
    @Transactional
    public ProductImageDTO updateImage(String id, MultipartFile file) throws IOException {
        ProductImage image = productImageRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new ResourceNotFoundException("Image not found with id: " + id));

        image.setImage(file.getBytes());
        return productImageMapper.toImageDTO(productImageRepository.save(image));
    }

    @Override
    @Transactional
    public void deleteImage(String id) {
        if (!productImageRepository.existsById(UUID.fromString(id))) {
            throw new ResourceNotFoundException("Image not found with id: " + id);
        }
        productImageRepository.deleteById(UUID.fromString(id));
    }
}
