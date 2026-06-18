package com.example.online_mart.service;

import com.example.online_mart.entity.Product;

import java.util.List;

public interface Productservice {

     Product saveproduct(Product product);

    List<Product> displayAllProduct();

    Product displayOneProduct (long id);

   Product updateProduct(long id,Product productr);

    void deleteProduct(long id);

}
