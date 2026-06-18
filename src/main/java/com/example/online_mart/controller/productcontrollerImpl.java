package com.example.online_mart.controller;

import com.example.online_mart.entity.Product;
import com.example.online_mart.service.Productservice;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class productcontrollerImpl implements Productcontroller {


    private final Productservice productservice;

    @Override
    public Product saveproduct(@RequestBody Product products)
    {

        return productservice.saveproduct(products);
    }

    @Override
    public List<Product> displayAllProduct()
    {
        return productservice.displayAllProduct();
    }

    @Override
    public Product displayOneProduct(@PathVariable Long id)
    {
        return productservice.displayOneProduct(id);
    }


    @Override
    public void deleteProduct(@PathVariable Long id)
    {
        productservice.deleteProduct(id);
    }

    @Override
    public Product updateProduct(@PathVariable Long id,@RequestBody Product product)
    {
        return productservice.updateProduct(id,product);
    }
}
