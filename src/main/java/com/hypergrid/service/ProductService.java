package com.hypergrid.service;

import com.hypergrid.dto.registerdto.ProductRegisterRequest;
import com.hypergrid.model.Product;

import java.util.List;

public interface ProductService {
    Product addProduct(ProductRegisterRequest productRegisterRequest);

    List<Product> findAllProductByVendorId(Long vendorId);

    List<Product> findAllProducts();

}
