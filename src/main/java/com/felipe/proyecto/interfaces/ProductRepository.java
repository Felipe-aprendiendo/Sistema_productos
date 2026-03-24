package com.felipe.proyecto.interfaces;

import com.felipe.proyecto.exceptions.InvalidProductException;
import com.felipe.proyecto.exceptions.ProductNotFoundException;
import com.felipe.proyecto.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    List<Product> findAll() throws InvalidProductException;

    Optional<Product> findById(Long id) throws ProductNotFoundException;

    void save(Product product);

    void delete(Long id);

    void update(Optional<Product> product) throws ProductNotFoundException;

    boolean existsById(Long id);

}
