package com.danish.EcoomercePipelineProject.ProductController;

import com.danish.EcoomercePipelineProject.ProductModel.Product;
import com.danish.EcoomercePipelineProject.ProductService.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService service;
    @PostMapping("/app/create")
    public Product insert(@RequestBody Product product)
    {
         return  service.createProduct(product);
    }
    @GetMapping("/app/products")
    public List<Product> viewAll()
    {
        return  service.viewProducts();
    }
}
