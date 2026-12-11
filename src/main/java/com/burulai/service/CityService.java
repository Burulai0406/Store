package com.burulai.service;

import com.burulai.model.City;
import com.burulai.model.Product;
import com.burulai.model.Store;

import java.util.List;

public interface CityService {
    List<Store> getAllStoresByBrand(String brand);
    List<Store> similarStoreTypes(Enum type, City city);
    List<Product> quantityTovar(int x, String ascOrDesc);

}
