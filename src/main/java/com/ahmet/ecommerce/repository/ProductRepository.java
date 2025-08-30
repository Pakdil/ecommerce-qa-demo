package com.ahmet.ecommerce.repository;

import com.ahmet.ecommerce.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<Product, Long> {

}

