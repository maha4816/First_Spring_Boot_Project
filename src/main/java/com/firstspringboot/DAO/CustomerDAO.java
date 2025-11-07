package com.firstspringboot.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.firstspringboot.entity.CustomerDetails;
import com.firstspringboot.repository.CustomerRepository;

@Repository
public class CustomerDAO {
	
	@Autowired
	CustomerRepository customerRepository;
	
	
	public CustomerDetails insertCustomerDetails(CustomerDetails customerDetails)
	{
		CustomerDetails details=customerRepository.save(customerDetails);
		return details;
	}
	
	public List<CustomerDetails> selectAllCustomerDetails() {
		List<CustomerDetails> listofcustomerdetails=customerRepository.findAll();
			return listofcustomerdetails;
		}
 
	public void removeCustomerByUsingEmailid(String emailid)
	{
	     Optional<CustomerDetails> singleObject=customerRepository.findById(emailid);
	     CustomerDetails customerDetails=singleObject.get();
	     customerRepository.delete(customerDetails);
		
//		customerRepository.deleteById(emailid);
	}
	public CustomerDetails updateCustomer(String emailid)
	{
		Optional<CustomerDetails> singleObject=customerRepository.findById(emailid);
	     CustomerDetails customerDetails=singleObject.get();
	     return customerDetails;
	}
	
	public CustomerDetails updateCustomerssss(CustomerDetails customerDetails) {
		return customerRepository.save(customerDetails);
	}
	
	public List<CustomerDetails> getCustomerByUsingName(String name)
	{
		return customerRepository.readByCustomername(name);
	}
	
	public List<CustomerDetails> getCustomerByUsingNameOrEmailidOrPasswordOrGenderOrAddress(String filter)
	{
		return customerRepository.getByCustomernameOrCustomeremailidOrGenderOrPasswordOrAddress(filter, filter, filter, filter, filter);
	}
	
	public CustomerDetails getCustomerLoginDetails(String emailid,String password) {
		
	 CustomerDetails customerDetails=customerRepository.getByCustomeremailidAndPassword(emailid, password);
	   return customerDetails;
	}

}
