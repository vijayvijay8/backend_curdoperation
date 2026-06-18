package com.example.online_mart.service;

import com.example.online_mart.entity.Product;
import com.example.online_mart.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductserviceImpl implements Productservice
{
    private final ProductRepository repo;

    @Override
    public Product saveproduct(Product product)
    {
        return repo.save(product);
    }

    @Override
    public List<Product> displayAllProduct()
    {
        return repo.findAll();
    }
    @Override
    public Product displayOneProduct(long id)
    {
        Optional<Product> pro= repo.findById(id);
        return pro.get();
    }
    @Override
    public void deleteProduct(long id)
    {
        Optional<Product> pro= repo.findById(id);
        repo.deleteById(id);
    }

    @Override
    public Product updateProduct(long id,Product product)
    {
        Optional<Product> pro= repo.findById(id);
        pro.get().setProductName(product.getProductName());
        pro.get().setPrice(product.getPrice());
        pro.get().setQuantity(product.getQuantity());
        pro.get().setAvilabletoaddress(product.getAvilabletoaddress());
        return repo.save(pro.get());
    }
}
