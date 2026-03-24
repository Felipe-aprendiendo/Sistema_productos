package com.felipe.proyecto.repository;


import com.felipe.proyecto.exceptions.InvalidProductException;
import com.felipe.proyecto.exceptions.ProductNotFoundException;
import com.felipe.proyecto.interfaces.ProductRepository;
import com.felipe.proyecto.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductRepositoryServices implements ProductRepository {

    private final List<Product> products =  new ArrayList<>();



    @Override
    public List<Product> findAll() throws InvalidProductException {
        if(products.isEmpty()) {
            throw new InvalidProductException("La lista de productos está vacía");
        }
        return products;
    }

    @Override
    public Optional<Product> findById(Long id) throws ProductNotFoundException {
        if(id == null) {
            throw  new ProductNotFoundException("No se ha encontrado el producto");
        }
        return products.stream().filter(product -> product.getId().equals(id))
                .findFirst();
    }

    @Override
    public void save(Product product) {
        products.add(product);
    }

    @Override
    public void delete(Long id) {
        products.removeIf(product -> product.getId().equals(id));
    }

    @Override
    public void update(Optional<Product> product) throws ProductNotFoundException {
        if(product.isPresent()) {
            Long idToUpdate = product.get().getId();
            int index = findIndexById(idToUpdate);
            if(index != -1){
                products.set(index, product.get()); //El metodo get() en Optional de Java se utiliza para extraer el valor contenido en el objeto
            }else{
                throw new ProductNotFoundException("El producto que quiere actualizar no existe");
            }
        }else {
            throw new ProductNotFoundException("El producto que quiere actualizar no existe");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return products.stream().anyMatch(product -> product.getId().equals(id));
    }

    private int findIndexById(Long id){
        for (int i = 0; i < products.size(); i++) {
            if(products.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }







}

