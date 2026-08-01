package com.danish.EcoomercePipelineProject.ProductService;

import com.danish.EcoomercePipelineProject.ProductModel.Product;
import com.danish.EcoomercePipelineProject.ProductRepository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {


    @Autowired
    ProductRepository repo;

    public Product createProduct(Product product)
    {
       return repo.save(product);

    }

    public List<Product> viewProducts( )
    {
        return repo.findAll();
    }


}
