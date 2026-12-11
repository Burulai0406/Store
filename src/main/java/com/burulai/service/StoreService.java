package com.burulai.service;

import com.burulai.model.Product;
import com.burulai.model.Store;

import java.util.List;

public interface StoreService {
   List<String>add(Store store);
   Store findById(Long id);
   String removeByBrand(String brand);
   List<Product>filterByBrand(List<Product>products);
   List<Product>getAllTovar();

}
