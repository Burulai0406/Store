package com.burulai.model;

import java.util.ArrayList;
import java.util.List;

public class City {
    private Long id;
    private String name;
    private List<Store> stores = new ArrayList<>();

    public City(Long id, String name, List<Store> stores) {
        this.id = id;
        this.name = name;
        this.stores = stores;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Store> getStores() {
        return stores;
    }

    public void setStores(List<Store> stores) {
        this.stores = stores;
    }

    @Override
    public String toString() {
        return "City{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", stores=" + stores +
                '}';
    }
}
