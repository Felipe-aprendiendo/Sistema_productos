package com.felipe.proyecto;

import com.felipe.proyecto.controller.ProductController;
import com.felipe.proyecto.interfaces.ProductRepository;
import com.felipe.proyecto.repository.ProductRepositoryServices;
import com.felipe.proyecto.service.ProductService;
import com.felipe.proyecto.view.ProductView;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ProductRepository productRepository = new ProductRepositoryServices();
        ProductService productService = new ProductService(productRepository);
        ProductController productController = new ProductController(productService);
        ProductView view = new ProductView(productController);

        view.showMenu();








    }
}