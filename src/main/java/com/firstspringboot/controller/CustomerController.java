package com.firstspringboot.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.firstspringboot.entity.CustomerDetails;
import com.firstspringboot.service.CustomerService;

@Controller
public class CustomerController {
	@Autowired
	CustomerService customerService;
	@RequestMapping("/registrationPage")
	public String customerRegistrationPage()
	{
		return "CustomerRegistration";
	}
	
	
	@RequestMapping("/customerRegistration")
	public String customerRegistration(CustomerDetails customerDetails,Model model)
	{
		 customerService.customerRegistrationDetails(customerDetails);
		return "redirect:/allcustomerDetails";
		
	}
	
	@RequestMapping("/allcustomerDetails")
	public String getAllCustomerDetails(Model model)
	{
		
		List<CustomerDetails> allCustomerDetails=customerService.selectCostmerDetails();
		model.addAttribute("allAttributes",allCustomerDetails);
		return "AllCustomerDetails";
	}
	
	@RequestMapping("/deletecustomer")
	public String deleteCustomerDetails(@RequestParam("emailid") String emailid)
	{
		customerService.deleteCustomerByUsingEmailid(emailid);
		return "redirect:/allcustomerDetails";
	}
	
	@RequestMapping("/UpdateCustomer")
	public String updateCustomerDetails(@RequestParam("emailid") String emailid,Model model)
	{
		CustomerDetails customerDetails=customerService.updateCustomerDetails(emailid);
		model.addAttribute("singleObject",customerDetails);
		return "UpdateCustomerDetails";
	}
	
	
	@RequestMapping("/updatecustomerdetails")
	public String updateCustomer(CustomerDetails customerDetails ) {
		
		customerService.updateCustomer(customerDetails);
		return "redirect:/allcustomerDetails";
	}
	
	@RequestMapping("/getbyname")
	public String getCustomerByUsingName(@RequestParam("customername")  String name,Model model)
	{
		
		List<CustomerDetails> customerName=customerService.getByUsingCustomerName(name);
		model.addAttribute("allAttributes",customerName);
		return "AllCustomerDetails";
	}
	
	@RequestMapping("/filtercustomer")
	public String searchByUsingNameOrEmailidOrPasswordOrGenderOrAddress(@RequestParam("filter")String filter, Model model)
	{
		List<CustomerDetails> list=customerService.getCustomerUsingNameOrEmailidOrPasswordOrGenderOrAddress(filter);
		model.addAttribute("allAttributes",list);
		return "AllCustomerDetails";
	}
	
	
}
