
package com.burulai.service.impl;

import com.burulai.dao.Database;
import com.burulai.model.City;
import com.burulai.model.Product;
import com.burulai.model.Store;
import com.burulai.service.CityService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CityServiceImpl implements CityService {

    @Override
    public List<Store> getAllStoresByBrand(String brand) {
        List<Store> result = new ArrayList<>();

        for (Store store : Database.stores) {
            for (Product product : store.getProducts()) {
                if (product.getBrand().equalsIgnoreCase(brand)) {
                    result.add(store);
                    break;
                }
            }
        }

        return result;
    }

    @Override
    public List<Store> similarStoreTypes(Enum type, City city) {
        List<Store> result = new ArrayList<>();

        for (Store store : city.getStores()) {
            if (store.getStoreType().equals(type)) {
                result.add(store);
            }
        }

        return result;
    }

    @Override
    public List<Product> quantityTovar(int x, String ascOrDesc) {
        List<Product> result = new ArrayList<>();

        for (Store store : Database.stores) {
            for (Product product : store.getProducts()) {
                if (product.getQuantity() > x) {
                    result.add(product);
                }
            }
        }

        if (ascOrDesc.equalsIgnoreCase("asc")) {
            result.sort(Comparator.comparingInt(Product::getQuantity));
        } else if (ascOrDesc.equalsIgnoreCase("desc")) {
            result.sort(Comparator.comparingInt(Product::getQuantity).reversed());
        }

        return result;
    }
}
