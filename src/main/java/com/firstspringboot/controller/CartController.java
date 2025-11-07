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
public class CartController {
	
	@Autowired
	CartService cartService;
	@Autowired
	ProductService productService;
	
	@RequestMapping("/loginpage")
	public String CustomerLoginPage() {
		return "CustomerLogin";
	}

	@RequestMapping("/login")
	public String getCustomerLogindetails(@RequestParam("emailid") String emailid,@RequestParam("password") String password,HttpServletRequest request,Model model) {
		System.out.println(emailid+ " "+password);
		CustomerDetails customerDetails=cartService.getCustomerLoginDetails(emailid, password);
		System.out.println(customerDetails);
		
	 if(customerDetails!=null) {
		 request.getSession().setAttribute("customername", customerDetails.getCustomername());
		 request.getSession().setAttribute("customeremailid",emailid);
			return "redirect:/allproductdetails";
		}
		else {
			return "CustomerLogin";
		}
	}
	
	@RequestMapping("/insertcart")
	public String insertCartdetails( @RequestParam("productid")int productid,HttpServletRequest request,Model model)
	{
		String emailid=(String)request.getSession().getAttribute("customeremailid");
		
		CartDetails cartDetails = new CartDetails();
		    cartDetails.setProductid(productid);
		    cartDetails.setCustomeremailid(emailid);
		    
		    cartService.insertCartDetails(cartDetails);

		    return "redirect:/allproductdetails";
		
	}
	
	@RequestMapping("/cartdetails")
	public String getPersonCartDetails(Model model,HttpServletRequest request)
	{

		String emailid=(String)request.getSession().getAttribute("customeremailid");
		List<CartDetails> getCartdetails=cartService.getPersonCartdetails(emailid);
		model.addAttribute("allAttributes",getCartdetails);
		
		
		return "CartDetails";
	}
	
	@RequestMapping("/deletecartdetail")
	public String deleteCartdetailsByUsingCartId(@RequestParam("cartid") int cartid,HttpServletRequest request)
	{
		cartService.deleteCartDetailsByUsingCartId(cartid);
		return "redirect:/cartdetails";
	}
	
}
