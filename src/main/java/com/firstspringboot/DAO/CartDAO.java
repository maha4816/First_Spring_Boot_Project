package com.firstspringboot.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.firstspringboot.entity.CartDetails;
import com.firstspringboot.repository.CartRepository;

@Repository
public class CartDAO {
	@Autowired
	CartRepository cartRepository;
	public CartDetails insertCartdetails(CartDetails cartDetails)
	{
		CartDetails details=cartRepository.save(cartDetails);
		return details;
	}
	public int cartCount(String emailid)
	{
		return cartRepository.countByCustomeremailid(emailid);
	}
	
	public List<CartDetails> getCartDetails()
	{
		List<CartDetails> cartDetails=cartRepository.findAll();
		return cartDetails;
	}
	
	public List<CartDetails> getPersonCartDetails(String emailid)
	{
		return cartRepository.findByCustomeremailid(emailid);
	}
	public void deleteCartDetailsByUsingCartId(int cartid)
	{
		cartRepository.deleteById(cartid);
	}

}
