package com.firstspringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.firstspringboot.DAO.CustomerDAO;
import com.firstspringboot.config.EmailConfig;
import com.firstspringboot.entity.CustomerDetails;
import com.firstspringboot.exception.CustomerException;

@Service
public class CustomerService {
	
	@Autowired
	CustomerDAO customerDAO;
	
	@Autowired
	EmailConfig emailConfig;
	
	public CustomerDetails customerRegistrationDetails(CustomerDetails customerDetails)
	{
		List<CustomerDetails> allcustomerdetail=customerDAO.selectAllCustomerDetails();
		CustomerDetails insertcustomerdeatils=new CustomerDetails();//create a new object to store valid data
		
		int emailcount=0;
		for (CustomerDetails customerDetails2 : allcustomerdetail) {
			if (customerDetails2.getCustomeremailid().equals(customerDetails.getCustomeremailid())) {
				emailcount++;
			}
		}
		if (emailcount==0) {
			
			insertcustomerdeatils.setCustomeremailid(customerDetails.getCustomeremailid());
			
		} else {
			
			throw new CustomerException("EmailId is Already Exists");
		}
		int mobileCount=0;
		
		for (CustomerDetails customerDetails2 : allcustomerdetail) {
			if (customerDetails2.getMobilenumber()==customerDetails.getMobilenumber()) {
				mobileCount++;
			}
		}
		if (mobileCount==0) {
			insertcustomerdeatils.setMobilenumber(customerDetails.getMobilenumber());
			
		} else {
			throw new CustomerException("MobileNumber is Already Exists");

		} 
		insertcustomerdeatils.setAddress(customerDetails.getAddress());
		insertcustomerdeatils.setCustomername(customerDetails.getCustomername());
		insertcustomerdeatils.setGender(customerDetails.getGender());
		insertcustomerdeatils.setPassword(customerDetails.getPassword());
		
		emailConfig.sendTextAsAResponse(insertcustomerdeatils.getCustomeremailid(), "Registration", insertcustomerdeatils.getCustomername()+"Registration is Successfull");
		
		 return customerDAO.insertCustomerDetails(insertcustomerdeatils);

		
	}
	 public List<CustomerDetails> selectCostmerDetails() {
		 return customerDAO.selectAllCustomerDetails();
	 }
	 
	 public void deleteCustomerByUsingEmailid(String emilid)
	 {
		 customerDAO.removeCustomerByUsingEmailid(emilid);
	 }
 
	 public CustomerDetails updateCustomerDetails(String emailid)
	 {
		 return customerDAO.updateCustomer(emailid);
	 }
	 
	 public CustomerDetails updateCustomer(CustomerDetails customerDetails)
	 {
		 return customerDAO.updateCustomerssss(customerDetails);
	 }
	 
	 public List<CustomerDetails> getByUsingCustomerName(String name)
	 {
		 return customerDAO.getCustomerByUsingName(name);
	 }
	 
	 public List<CustomerDetails> getCustomerUsingNameOrEmailidOrPasswordOrGenderOrAddress(String filter)
	 {
		 return customerDAO.getCustomerByUsingNameOrEmailidOrPasswordOrGenderOrAddress(filter);
	 }
	
}