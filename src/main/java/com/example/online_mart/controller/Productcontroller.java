package com.example.online_mart.controller;

import com.example.online_mart.entity.Product;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RequestMapping("/online")
public interface Productcontroller
{

      @PostMapping("/save")
      Product saveproduct( Product products);

      @GetMapping("/view")
      List<Product> displayAllProduct();

      @GetMapping("/one/{id}")
      Product displayOneProduct( Long id);

      @DeleteMapping("/delete/{id}")
      void deleteProduct( Long id);

      @PutMapping("/update/{id}")
      Product updateProduct( Long id,  Product product);
}