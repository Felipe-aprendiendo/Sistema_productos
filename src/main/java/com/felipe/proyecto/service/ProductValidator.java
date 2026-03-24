package com.felipe.proyecto.service;

import com.felipe.proyecto.exceptions.InvalidProductException;
import com.felipe.proyecto.model.Product;

public class ProductValidator {

    public static void validate(Product product) throws InvalidProductException {
        if(product.getPrice() <= 0){
            throw new InvalidProductException("El precio debe ser mayor a 0");
        }
        if(product.getStock() < 0){
            throw new InvalidProductException("El stock no puede ser negativo");
        }
    }






}
