package org.example._444.service;

import org.example._444.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private List<Product> products = new ArrayList<>();

    public List<Product> getAll(){
        return products;
    }

    public void add(Product p){
        products.add(p);
    }

    public Product findById(int id){
        for(Product p:products){
            if(p.getId()==id) return p;
        }
        return null;
    }

    public void delete(int id){
        products.removeIf(p -> p.getId()==id);
    }
}