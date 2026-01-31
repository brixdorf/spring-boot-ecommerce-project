package com.fpstrends.ecommerce.service;

import com.fpstrends.ecommerce.dto.ProductDto;
import com.fpstrends.ecommerce.exception.ResourceNotFoundException;
import com.fpstrends.ecommerce.model.Category;
import com.fpstrends.ecommerce.model.Product;
import com.fpstrends.ecommerce.repository.CategoryRepository;
import com.fpstrends.ecommerce.repository.ProductRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final SequenceGeneratorService sequenceGeneratorService;

    private final String UPLOAD_DIR = "uploads/products/";

    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository, SequenceGeneratorService sequenceGeneratorService) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.sequenceGeneratorService = sequenceGeneratorService;
    }

    @Override
    @CacheEvict(value = "products", allEntries = true)
    public ProductDto.Response createProduct(ProductDto.Request request) {
        Category category = categoryRepository.findById(request.getCategoryId()).orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        Product product = new Product();
        product.setId(sequenceGeneratorService.generateSequence(Product.SEQUENCE_NAME));
        mapRequestToProduct(request, product, category);

        Product savedProduct = productRepository.save(product);
        return mapProductToResponse(savedProduct);
    }

    @Override
    @CacheEvict(value = "products", allEntries = true)
    public ProductDto.Response updateProduct(Long id, ProductDto.Request request) {
        Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Category category = categoryRepository.findById(request.getCategoryId()).orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        mapRequestToProduct(request, product, category);

        Product updatedProduct = productRepository.save(product);
        return mapProductToResponse(updatedProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found");
        }
        productRepository.deleteById(id);
    }

    @Override
    public ProductDto.Response getProduct(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        return mapProductToResponse(product);
    }

    @Override
    @Cacheable(value = "products")
    public Page<ProductDto.Response> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable).map(this::mapProductToResponse);
    }

    @Override
    public Page<ProductDto.Response> searchProducts(String query, Double minPrice, Double maxPrice, Long categoryId, Pageable pageable) {
        return productRepository.findByCriteria(query, minPrice, maxPrice, categoryId, pageable).map(this::mapProductToResponse);
    }

    @Override
    public ProductDto.CategoryResponse createCategory(ProductDto.CategoryRequest request) {
        Category category = new Category();
        category.setId(sequenceGeneratorService.generateSequence(Category.SEQUENCE_NAME));
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        return mapCategoryToResponse(categoryRepository.save(category));
    }

    @Override
    public Page<ProductDto.CategoryResponse> getAllCategories(Pageable pageable) {
        return categoryRepository.findAll(pageable).map(this::mapCategoryToResponse);
    }

    @Override
    public String uploadProductImage(Long productId, MultipartFile file) throws IOException {
        Product product = productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        String imageUrl = "/uploads/products/" + fileName;
        product.setImageUrl(imageUrl);
        productRepository.save(product);

        return imageUrl;
    }

    private void mapRequestToProduct(ProductDto.Request request, Product product, Category category) {
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        product.setCategory(category);
        if (request.getImageUrl() != null) {
            product.setImageUrl(request.getImageUrl());
        }
    }

    private ProductDto.Response mapProductToResponse(Product product) {
        return ProductDto.Response.builder().id(product.getId()).name(product.getName()).description(product.getDescription()).price(product.getPrice()).stockQuantity(product.getStockQuantity()).imageUrl(product.getImageUrl()).categoryId(product.getCategory().getId()).categoryName(product.getCategory().getName()).build();
    }

    private ProductDto.CategoryResponse mapCategoryToResponse(Category category) {
        return ProductDto.CategoryResponse.builder().id(category.getId()).name(category.getName()).description(category.getDescription()).build();
    }
}
