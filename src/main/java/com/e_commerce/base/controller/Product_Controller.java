package com.e_commerce.base.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.e_commerce.base.model.Product;
import com.e_commerce.base.service.Product_Service;

@RestController
@RequestMapping("/product")
@CrossOrigin(origins = "http://localhost:3000")
public class Product_Controller {

    @Autowired
    private Product_Service prod_service;

    @PostMapping("/saveDetails")
    public Product create(@RequestBody Product product) {
        return prod_service.saveDetails(product);
    }
    
    @GetMapping("/getAll")
    public List<Product> allinlist(){
    	return prod_service.getAllList();
    }
    
    @GetMapping("/{id}")
    public Product one(@PathVariable("id") Long id) { 
        return prod_service.getOne(id);


    }
    @PutMapping("/{id}")
    public Product update(@PathVariable("id") Long id, @RequestBody Product p) {
        Product produ = prod_service.updateDetails(id, p);
        return produ;
    }
    
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        prod_service.deleteData(id);
    }
}   