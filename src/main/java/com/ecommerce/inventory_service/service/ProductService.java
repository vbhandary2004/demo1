package com.ecommerce.inventory_service.service;

import com.ecommerce.inventory_service.dto.ProductDto;

import java.util.List;

public interface ProductService {
    List<ProductDto> getAllProduct();

    ProductDto getById(Long id);
}
