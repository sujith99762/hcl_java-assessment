package com.HCL.Sujith.repository;

import com.HCL.Sujith.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository

        extends JpaRepository<Product, Integer> {

}