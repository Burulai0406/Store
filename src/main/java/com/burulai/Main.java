
package com.burulai;

import com.burulai.dao.Database;
import com.burulai.enums.StoreType;
import com.burulai.model.City;
import com.burulai.model.Product;
import com.burulai.model.Store;
import com.burulai.service.impl.CityServiceImpl;
import com.burulai.service.impl.StoreServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StoreServiceImpl storeService = new StoreServiceImpl();
        CityServiceImpl cityService = new CityServiceImpl();

        while (true) {
            System.out.println("""
                    -------- ONLINE SHOP --------
                    1. Add Store
                    2. Find Store By Id
                    3. Remove Product By Brand
                    4. Get All Products
                    5. Get Stores By Brand
                    6. Similar Store Types
                    7. Quantity Tovar ASC / DESC
                    0. Exit
                    """);

            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Store id: ");
                    Long id = scanner.nextLong();
                    scanner.nextLine();

                    System.out.print("Store name: ");
                    String name = scanner.nextLine();

                    System.out.println("Store type: ELECTRONICS, SUPERMARKET, CLOTHING, GROCERY");
                    StoreType type = StoreType.valueOf(scanner.nextLine().toUpperCase());

                    System.out.print("Location: ");
                    String location = scanner.nextLine();

                    List<Product> products = new ArrayList<>();

                    System.out.print("How many products: ");
                    int count = scanner.nextInt();
                    scanner.nextLine();

                    for (int i = 0; i < count; i++) {
                        System.out.print("Product id: ");
                        Long productId = scanner.nextLong();
                        scanner.nextLine();

                        System.out.print("Product name: ");
                        String productName = scanner.nextLine();

                        System.out.print("Brand: ");
                        String brand = scanner.nextLine();

                        System.out.print("Quantity: ");
                        int quantity = scanner.nextInt();

                        System.out.print("Price: ");
                        double price = scanner.nextDouble();
                        scanner.nextLine();

                        Product product = new Product(
                                productId, productName, brand, quantity, price
                        );

                        products.add(product);
                    }

                    Store store = new Store(id, name, type, location, products);

                    System.out.println(storeService.add(store));
                }

                case 2 -> {
                    System.out.print("Enter store id: ");
                    Long id = scanner.nextLong();

                    System.out.println(storeService.findById(id));
                }

                case 3 -> {
                    scanner.nextLine();

                    System.out.print("Enter brand: ");
                    String brand = scanner.nextLine();

                    System.out.println(storeService.removeByBrand(brand));
                }

                case 4 -> {
                    System.out.println(storeService.getAllTovar());
                }

                case 5 -> {
                    scanner.nextLine();

                    System.out.print("Enter brand: ");
                    String brand = scanner.nextLine();

                    System.out.println(cityService.getAllStoresByBrand(brand));
                }

                case 6 -> {
                    scanner.nextLine();

                    System.out.print("Enter city name: ");
                    String cityName = scanner.nextLine();

                    City city = null;

                    for (City c : Database.cities) {
                        if (c.getName().equalsIgnoreCase(cityName)) {
                            city = c;
                        }
                    }

                    if (city != null) {
                        System.out.println("Enter store type:");
                        StoreType type = StoreType.valueOf(scanner.nextLine().toUpperCase());

                        System.out.println(cityService.similarStoreTypes(type, city));
                    } else {
                        System.out.println("City not found!");
                    }
                }

                case 7 -> {
                    System.out.print("Enter quantity: ");
                    int x = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter asc or desc: ");
                    String ascOrDesc = scanner.nextLine();

                    System.out.println(cityService.quantityTovar(x, ascOrDesc));
                }

                case 0 -> {
                    System.out.println("Program finished!");
                    return;
                }

                default -> System.out.println("Wrong choice!");
            }
        }
    }
}
