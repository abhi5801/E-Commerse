package com.e_commerce.base.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.e_commerce.base.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long>{
	

}
