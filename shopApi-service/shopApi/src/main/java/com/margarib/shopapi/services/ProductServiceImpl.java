package com.margarib.shopapi.services;

import com.margarib.shopapi.datasource.entities.Product;
import com.margarib.shopapi.datasource.entities.Supplier;
import com.margarib.shopapi.datasource.repositories.ProductRepository;
import com.margarib.shopapi.datasource.repositories.SupplierRepository;
import com.margarib.shopapi.exeptions.ResourceNotFoundException;
import com.margarib.shopapi.mappers.ProductMapper;
import com.margarib.shopapi.web.dto.ProductCreateDTO;
import com.margarib.shopapi.web.dto.ProductDTO;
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
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final SupplierRepository supplierRepository;
    private final ProductMapper productMapper;

    @Override
    @Transactional
    public ProductCreateDTO createProduct(ProductCreateDTO productCreateDTO) {
        Supplier supplier = supplierRepository.findById(productCreateDTO.getSupplierId())
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found"));

        Product product = productMapper.toProduct(productCreateDTO);
        product.setSupplier(supplier);

        return productMapper.toProductCreateDTO(productRepository.save(product));
    }

    @Override
    @Transactional(readOnly = true)
    public ProductDTO getProductById(Integer productId) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + productId));
        return productMapper.toProductDTO(product);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> getAllProducts(Integer limit, Integer offset) {
        Pageable pageable = PageRequest.of(offset == null ? 0 : offset, limit == null ? Integer.MAX_VALUE : limit);
        Page<Product> products = productRepository.findAll(pageable);
        return products.stream()
                .map(productMapper::toProductDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void decreaseStock(Integer productId, Integer amount) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + productId));
        if (product.getAvailableStock() < amount) {
            throw new IllegalArgumentException("Not enough stock");
        }

        productRepository.decreaseStock(productId, amount);
    }

    @Override
    @Transactional
    public void deleteProduct(Integer productId) {
        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException("Product not found with id " + productId);
        }
        productRepository.deleteById(productId);
    }
}
