package com.hypergrid.repository;

import com.hypergrid.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long>
{
    List<Product> findByUpdatedById(Long vendorId);

}