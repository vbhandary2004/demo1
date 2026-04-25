package com.ecommerce.inventory_service.service.impl;

import com.ecommerce.inventory_service.dto.ProductDto;
import com.ecommerce.inventory_service.entity.Product;
import com.ecommerce.inventory_service.repository.ProductRepository;
import com.ecommerce.inventory_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class productServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper mapper;

    @Override
    public List<ProductDto> getAllProduct() {
        List<Product> inventories=productRepository.findAll();
        return inventories.stream()
                .map(product-> mapper.map(product, ProductDto.class))
                .toList();
    }

    @Override
    public ProductDto getById(Long id) {
        Optional<Product> productDto= productRepository.findById(id);
        return productDto.map(product -> mapper.map(product, ProductDto.class))
                .orElseThrow(()-> new RuntimeException("No product found"));
    }
}
