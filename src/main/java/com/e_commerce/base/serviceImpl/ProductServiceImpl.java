package com.e_commerce.base.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.e_commerce.base.model.Product;
import com.e_commerce.base.repository.ProductRepository;
import com.e_commerce.base.service.Product_Service;

@Service
public class ProductServiceImpl implements Product_Service {

	@Autowired
	private ProductRepository productRepo;

	@Override
	public Product saveDetails(Product pro) {
		return productRepo.save(pro);
	}

	@Override
	public List<Product> getAllList() {
		// TODO Auto-generated method stub
		return productRepo.findAll();
	}

	@Override
	public Product getOne(Long id) {
		return productRepo.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));

	}

	@Override
	public Product updateDetails(Long id, Product p) {
	    Product existingProduct = productRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

	    existingProduct.setName(p.getName());
	    existingProduct.setDescription(p.getDescription());
	    existingProduct.setPrice(p.getPrice());
	    existingProduct.setImageUrl(p.getImageUrl());
	    existingProduct.setStock(p.getStock());

	    return productRepo.save(existingProduct);
	}

	@Override
	public void deleteData(Long id) {
		productRepo.deleteById(id);
		
	}
//	@Override
//	public void deleteData(Long id) {
//	    // Check if product exists first
//	    Product existingProduct = productRepo.findById(id)
//	            .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
//
//	    // Delete the product
//	    productRepo.delete(existingProduct);
//	}
	
}
