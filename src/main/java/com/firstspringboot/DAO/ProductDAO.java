package com.firstspringboot.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.firstspringboot.entity.ProductDetails;
import com.firstspringboot.repository.ProductRepository;

@Repository
public class ProductDAO {

	@Autowired
	ProductRepository productRepository;
	public ProductDetails insertProductDetails(ProductDetails productDetails)
	{
		ProductDetails details=productRepository.save(productDetails);
	     return details;
	}
	public List<ProductDetails> getAllProductDetails() {
		List<ProductDetails> listofProductDetails=productRepository.findAll();
	      return listofProductDetails;
	}
	public List<ProductDetails> searchByUsingProductNameOrcategoryOrBrand(String search)
	{
		return productRepository.readByProductnameOrCategoryOrBrand(search, search, search);
	}
}
