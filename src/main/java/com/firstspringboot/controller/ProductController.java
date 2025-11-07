package com.firstspringboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.firstspringboot.entity.CartDetails;
import com.firstspringboot.entity.CustomerDetails;
import com.firstspringboot.entity.ProductDetails;
import com.firstspringboot.service.CartService;
import com.firstspringboot.service.ProductService;

import jakarta.servlet.http.HttpServletRequest;
@Controller
public class ProductController {
	

    @Autowired
	ProductService productService;
    @Autowired
    CartService cartService;
	
	@RequestMapping("/productPage")
	public String addProductpage()
	{
		return "AddProductPage";
	}
	
	@RequestMapping("/insertproduct")
	public String insertProductDetails(ProductDetails productDetails) {
		
		productService.insertProductDetails(productDetails);
	     System.out.println("inserted");
	     return "redirect:/allproductdetails";
	}

	@RequestMapping("/allproductdetails")
	public String getAllProductDetails(String customerName,Model model,HttpServletRequest request) {
		List<ProductDetails> listOfProductDetails=productService.getAllProductdetails();
		 String name=(String)request.getSession().getAttribute("customername");
		 if(name!=null)
		 {
				model.addAttribute("customer",name);
				System.out.println(name);
		 }
		 model.addAttribute("allAttributes",listOfProductDetails);
		String emailid =(String) request.getSession().getAttribute("customeremailid");
		 int cartCount=cartService.cartCount(emailid);
		    model.addAttribute("cartCount", cartCount);
		return "AllProductDetails";
	}
	
	@RequestMapping("/filter")
	public String searchByUsingProductNameOrcategoryOrBrand(@RequestParam("search") String search,Model model,HttpServletRequest request)
	{
		List<ProductDetails> filteredproductDetails=productService.searchByUsingProductNameOrcategoryOrBrand(search);
		model.addAttribute("allAttributes",filteredproductDetails);
		
		return "AllProductDetails";
	}
	

}
