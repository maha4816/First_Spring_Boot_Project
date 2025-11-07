package com.firstspringboot.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;

import com.firstspringboot.entity.CartDetails;

public interface CartRepository extends JpaRepository<CartDetails, Integer>{

	 int countByCustomeremailid(String customeremailid);
	 List<CartDetails> findByCustomeremailid(String emailid);

}
