package com.felipe.proyecto.controller;

import com.felipe.proyecto.exceptions.InvalidProductException;
import com.felipe.proyecto.exceptions.ProductNotFoundException;
import com.felipe.proyecto.model.Product;
import com.felipe.proyecto.service.ProductService;
import com.felipe.proyecto.utils.Validates;

import java.io.InvalidObjectException;
import java.util.List;
import java.util.Optional;

public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }



    public void addProduct(Product product) throws InvalidProductException, InvalidObjectException {
        Validates.validateObject(product, "El producto no puede ser un dato nulo");
        productService.saveProduct(product);
    }


    public void removeProduct(Long id) throws ProductNotFoundException, InvalidProductException {
        Validates.validateNumber(id, "El ID del producto que desea remover no puede ser nulo");
        productService.deleteProduct(id);
    }


    public List<Product> getAllProduct() throws InvalidProductException {
        return productService.getAllProducts();
    }


    public Optional<Product> getProductById(Long id) throws ProductNotFoundException, InvalidProductException {
        Validates.validateNumber(id, "El ID del producto que desea remover no puede ser nulo");
        return productService.getProductById(id);
    }


    public void updateProduct(Product product) throws ProductNotFoundException, InvalidObjectException, InvalidProductException {
        Validates.validateObject(product, "El producto no puede ser un dato nulo");
        productService.updateProduct(product);
    }









}
