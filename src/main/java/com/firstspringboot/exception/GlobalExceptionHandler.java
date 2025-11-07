package com.firstspringboot.exception;

import java.util.NoSuchElementException;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ResponseBody
	/* exception handler is used to specify the which class exception can be handled*/
	@ExceptionHandler(CustomerException.class)
	public String customerRelatedException(CustomerException customerException)
	{
		String exceptionmsg=customerException.getExceptionmsg();
		return exceptionmsg;
	}
//	@ResponseBody
//	@ExceptionHandler(NoSuchElementException)
//	public void getMethodRelatedException()
//	{
//		return no.getLocalizedMessage();
//	}
	
	@ExceptionHandler(CartException.class)
	public String CartRelatedExceptionhandler(CartException cartException,Model model,HttpServletRequest request)
	{
		String exceptionmsg=cartException.getExceptionmsg();
		request.getSession().setAttribute("msg", exceptionmsg);
		model.addAttribute("msg", exceptionmsg);
		return "forward:/allproductdetails";
	}
}
