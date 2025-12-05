package com.shopzen.shopzen.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shopzen.shopzen.entity.FAQ;

@Repository
public interface FAQRepository extends JpaRepository<FAQ, Long> {
	List<FAQ> findAllByProductId(Long productsId);

}
