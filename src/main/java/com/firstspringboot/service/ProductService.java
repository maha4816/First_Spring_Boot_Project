package com.firstspringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.firstspringboot.DAO.CartDAO;
import com.firstspringboot.DAO.CustomerDAO;
import com.firstspringboot.DAO.ProductDAO;
import com.firstspringboot.entity.CartDetails;
import com.firstspringboot.entity.CustomerDetails;
import com.firstspringboot.entity.ProductDetails;
import com.firstspringboot.exception.CartException;

@Service
public class ProductService {

	@Autowired
	ProductDAO productDAO;
	@Autowired
	CustomerDAO customerDAO;
	@Autowired
	CartDAO cartDAO;
	public ProductDetails insertProductDetails(ProductDetails productDetails)
	{
		 return productDAO.insertProductDetails(productDetails);
	}
	public CustomerDetails getCustomerLoginDetails(String emailid,String password) {
		CustomerDetails customerDetails=customerDAO.getCustomerLoginDetails(emailid, password);
	     System.out.println(customerDetails);
	     return customerDetails;
	}
	public List<ProductDetails> getAllProductdetails()
	{
		List<ProductDetails> listOfproductDetails=productDAO.getAllProductDetails();
	     return listOfproductDetails;
	}
	public List<ProductDetails> searchByUsingProductNameOrcategoryOrBrand(String search)
	{
		return productDAO.searchByUsingProductNameOrcategoryOrBrand(search);
	}
	
	
}
