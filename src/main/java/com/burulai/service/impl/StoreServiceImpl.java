
package com.burulai.service.impl;

import com.burulai.dao.Database;
import com.burulai.model.Product;
import com.burulai.model.Store;
import com.burulai.service.StoreService;

import java.util.ArrayList;
import java.util.List;

public class StoreServiceImpl implements StoreService {

    @Override
    public List<String> add(Store store) {
        Database.stores.add(store);

        List<String> result = new ArrayList<>();
        result.add("Store successfully added!");

        return result;
    }

    @Override
    public Store findById(Long id) {
        for (Store store : Database.stores) {
            if (store.getId().equals(id)) {
                return store;
            }
        }
        return null;
    }

    @Override
    public String removeByBrand(String brand) {
        for (Store store : Database.stores) {
            for (Product product : store.getProducts()) {
                if (product.getBrand().equalsIgnoreCase(brand)) {
                    store.getProducts().remove(product);
                    return "Product successfully deleted!";
                }
            }
        }
        return "Product not found!";
    }

    @Override
    public List<Product> filterByBrand(List<Product> products) {
        List<Product> result = new ArrayList<>();

        for (Product product : products) {
            if (product.getBrand() != null) {
                result.add(product);
            }
        }

        return result;
    }

    @Override
    public List<Product> getAllTovar() {
        List<Product> result = new ArrayList<>();

        for (Store store : Database.stores) {
            result.addAll(store.getProducts());
        }

        return result;
    }
}
