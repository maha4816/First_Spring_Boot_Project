package com.firstspringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.firstspringboot.DAO.CartDAO;
import com.firstspringboot.DAO.CustomerDAO;
import com.firstspringboot.entity.CartDetails;
import com.firstspringboot.entity.CustomerDetails;
import com.firstspringboot.exception.CartException;

@Service
public class CartService {
	@Autowired
	CartDAO cartDAO;
	@Autowired
	CustomerDAO customerDAO;
	
	public void insertCartDetails(CartDetails cartDetails)
	{
		List< CartDetails> allCartDetails=cartDAO.getCartDetails();
		boolean alreadyExists=false;
		
		    for(CartDetails eachCart:allCartDetails) {
		    	if(eachCart.getProductid()==cartDetails.getProductid()&&eachCart.getCustomeremailid().equals(cartDetails.getCustomeremailid()))
		    	{
		    		alreadyExists=true;
		    		break;
		    	}
			    }
		    if(!alreadyExists) {
		 cartDAO.insertCartdetails(cartDetails);
		 System.out.println("data is inserteed");
		    }
		    else
		    {
		    	throw new CartException("Product Already Added");
		    }
	}
	public CustomerDetails getCustomerLoginDetails(String emailid,String password) {
		CustomerDetails customerDetails=customerDAO.getCustomerLoginDetails(emailid, password);
	     System.out.println(customerDetails);
	     return customerDetails;
	}
	
	public int cartCount(String emailid)
	{
		return cartDAO.cartCount(emailid);
	}
	
	public List<CartDetails> getCarddetails()
	{
		return cartDAO.getCartDetails();
	}
	public List<CartDetails> getPersonCartdetails(String emailid)
	{
		return cartDAO.getPersonCartDetails(emailid);
	}
	public void deleteCartDetailsByUsingCartId(int cartid)
	{
		cartDAO.deleteCartDetailsByUsingCartId(cartid);
	}

}
