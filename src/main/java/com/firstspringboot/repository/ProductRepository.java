package com.firstspringboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.firstspringboot.entity.ProductDetails;

public interface ProductRepository extends JpaRepository<ProductDetails,Integer> {
            List<ProductDetails>readByProductnameOrCategoryOrBrand(String search1,String search2,String search3);
}
