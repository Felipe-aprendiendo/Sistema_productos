package com.felipe.proyecto.view;

import com.felipe.proyecto.controller.ProductController;
import com.felipe.proyecto.exceptions.InvalidProductException;
import com.felipe.proyecto.exceptions.ProductNotFoundException;
import com.felipe.proyecto.model.Product;
import com.felipe.proyecto.model.ProductCategory;

import java.io.InvalidObjectException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ProductView {

    private final ProductController productController;
    private final Scanner scanner;

    public ProductView(ProductController productController) {
        this.productController = productController;
        scanner = new Scanner(System.in);
    }


    public void showMenu() {
        while (true) {
            System.out.println("\n***** Bienvenido al sistema de administración *****");
            System.out.println("Seleccione una opción");
            System.out.println("1. Agregar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Buscar producto por ID");
            System.out.println("4. Eliminar producto por ID");
            System.out.println("5. Modificar producto por ID");
            System.out.println("6. Salir");
            System.out.println("Opción: ");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> addProduct();
                case 2 -> showAllProducts();
                case 3 -> findByIdProduct();
                case 4 -> deleteProduct();
                case 5 -> updateProduct();
                case 6 -> {
                    scanner.close();
                    return;
                }
                default -> {
                    System.out.println("Ingrese una opción válida (1 al 6)");
                }

            }


        }
    }

    //Métodos del menú
    private void addProduct() {
        try {
            long id = readValidLong("Ingrese el id del producto", 0);
            String name = readNonEmptyStrin("Ingrese el nombre del producto");
            double price = readValidDouble("Ingrese el precio del producto", 10);
            int stock = readValidInteger("Ingrese el stock del producto", 1);
            String categoryString = readNonEmptyStrin("Ingrese la categoría del producto: \nELECTRÓNICOS, COMIDAS, LIBROS, OTROS");
            ProductCategory category = ProductCategory.valueOf(categoryString.trim().toUpperCase());

            Product product = new Product(id, name, price, stock, category);
            productController.addProduct(product);
        } catch (InvalidProductException | InvalidObjectException e) {
            System.out.println("Error: " + e.getMessage());
        }catch(IllegalArgumentException e) {
            System.out.println("La categoría no existe");
        }
    }


    private void showAllProducts() {
        try {
            List<Product> products = productController.getAllProduct();
            products.forEach(this::showProduct);
        } catch (InvalidProductException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private void findByIdProduct() {
        try {
            long id = readValidLong("Ingrese el id del producto", 0);
            Optional<Product> product = productController.getProductById(id);
            if (product.isPresent()) {
                Product product1 = product.get();
                showProduct(product1);
            } else {
                System.out.println("El producto no se encuentra en la base de datos");
            }
        } catch (ProductNotFoundException | InvalidProductException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private void deleteProduct() {
        try {
            long id = readValidLong("Ingrese el id del producto", 0);
            productController.removeProduct(id);
        } catch (ProductNotFoundException | InvalidProductException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private void updateProduct() {
        try {
            long id = readValidLong("Ingrese el id del producto", 0);
            Optional<Product> product = productController.getProductById(id);
            if (product.isPresent()) {
                System.out.println("Producto a modificar");
                Product product1 = product.get();
                showProduct(product1);
                System.out.println("Seleccione el campo que desea modificar: ");
                System.out.println("1. Nombre del producto");
                System.out.println("2. Precio del producto");
                System.out.println("3. Stock del producto");
                System.out.println("4. Categoría del producto");
                System.out.println("5. Todos los campos");
                System.out.println("6 Salir");
                int option = scanner.nextInt();
                scanner.nextLine();
                switch (option) {
                    case 1 -> product.get().setName(readNonEmptyStrin("Ingrese el nuevo nombre del producto: "));
                    case 2 -> product.get().setPrice(readValidDouble("Ingrese el nuevo precio del producto: ", 1));
                    case 3 -> product.get().setStock(readValidInteger("Ingrese el nuevo stock del producto: ", 1));
                    case 4 -> {
                        String categoryString = readNonEmptyStrin("Ingrese la nueva categoría del producto: \nELECTRÓNICOS, COMIDAS, LIBROS, OTROS");
                        product.get().setCategory(ProductCategory.valueOf(categoryString.trim().toUpperCase()));
                    }
                    case 5 -> {
                        product.get().setName(readNonEmptyStrin("Ingrese el nuevo nombre del producto: "));
                        product.get().setPrice(readValidDouble("Ingrese el nuevo precio del producto: ", 1));
                        product.get().setStock(readValidInteger("Ingrese el nuevo stock del producto: ", 1));
                        String categoryString = readNonEmptyStrin("Ingrese la nueva categoría del producto: \nELECTRÓNICOS, COMIDAS, LIBROS, OTROS");
                        product.get().setCategory(ProductCategory.valueOf(categoryString.trim().toUpperCase()));
                    }
                    case 6 -> {
                        return;
                    }
                }

                productController.updateProduct(product1);
            } else {
                System.out.println("El producto no se encuentra en la base de datos");
            }
        } catch (ProductNotFoundException | InvalidProductException | InvalidObjectException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    //Validaciones para los métodos de arriba
    private String readNonEmptyStrin(String message) {
        String input;
        do {
            System.out.println(message);
            input = scanner.nextLine().trim();
            if (input.length() < 3) {
                System.out.println("El valor no puede estar vacío o el nombre es muy corto");
            }
        } while (input.length() < 3);
        return input;
    }

    private long readValidLong(String message, long min) {
        long value;
        do {
            System.out.println(message);
            String input = scanner.nextLine().trim();
            try {
                value = Long.parseLong(input);

                if (value < min) {
                    System.out.println("El valor debe ser al menos " + min);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ha ocurrido un error: " + e.getMessage());
            }
        } while (true);
    }


    private int readValidInteger(String message, long min) {
        int value;
        do {
            System.out.println(message);
            String input = scanner.nextLine().trim();
            try {
                value = Integer.parseInt(input);

                if (value < min) {
                    System.out.println("El valor debe ser al menos " + min);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ha ocurrido un error: " + e.getMessage());
            }
        } while (true);
    }


    private double readValidDouble(String message, long min) {
        double value;
        do {
            System.out.println(message);
            String input = scanner.nextLine().trim();
            try {
                value = Double.parseDouble(input);

                if (value < min) {
                    System.out.println("El valor debe ser al menos " + min);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ha ocurrido un error: " + e.getMessage());
            }
        } while (true);
    }


    private void showProduct(Product product) {
        System.out.println("\n*** Producto ***");
        System.out.println("Id: " + product.getId());
        System.out.println("Nombre: " + product.getName());
        System.out.println("Precio: " + product.getPrice());
        System.out.println("Stock: " + product.getStock());
        System.out.println("Categoria: " + product.getCategory());
        System.out.println("____________________________________");
    }


}
