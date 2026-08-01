package com.danish.EcoomercePipelineProject.ProductRepository;

import com.danish.EcoomercePipelineProject.ProductModel.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {



}
