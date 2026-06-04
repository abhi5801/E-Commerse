package com.e_commerce.base.service;

import java.util.List;

import com.e_commerce.base.model.Product;

public interface Product_Service {
	Product saveDetails(Product product);

	List<Product> getAllList();

	Product getOne(Long id);

	Product updateDetails(Long id, Product p);

	void deleteData(Long id);

}
