package com.example.productService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.productService.model.ProductModel;


@Repository
public interface ProductRepository extends JpaRepository<ProductModel, Long> {
	@Query(
			  nativeQuery = true,
			  value = "SELECT p.* FROM productservice.product_model AS p " +
			          "LEFT JOIN userService.user AS u ON p.uid = u.id " +
			          "WHERE u.id = :userId"
			)
			ProductModel findProductById(@Param("userId") int userId);

}
