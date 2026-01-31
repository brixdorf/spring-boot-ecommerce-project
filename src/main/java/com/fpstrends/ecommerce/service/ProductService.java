package com.fpstrends.ecommerce.service;

import com.fpstrends.ecommerce.dto.ProductDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ProductService {
    ProductDto.Response createProduct(ProductDto.Request request);

    ProductDto.Response updateProduct(Long id, ProductDto.Request request);

    void deleteProduct(Long id);

    ProductDto.Response getProduct(Long id);

    Page<ProductDto.Response> getAllProducts(Pageable pageable);

    Page<ProductDto.Response> searchProducts(String query, Double minPrice, Double maxPrice, Long categoryId, Pageable pageable);

    ProductDto.CategoryResponse createCategory(ProductDto.CategoryRequest request);

    Page<ProductDto.CategoryResponse> getAllCategories(Pageable pageable);

    String uploadProductImage(Long productId, MultipartFile file) throws IOException;
}
