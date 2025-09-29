package com.hypergrid.service;

import com.hypergrid.dto.registerdto.ProductRegisterRequest;
import com.hypergrid.model.Product;
import com.hypergrid.model.Vendor;
import com.hypergrid.repository.ProductRepository;
import com.hypergrid.repository.VendorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductServiceImp implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private VendorRepository vendorRepository;

    @Override
    public Product addProduct(ProductRegisterRequest req) {
        // Fetch Vendor by ID
        Vendor vendor = vendorRepository.findById(req.getVendorId())
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        Product product = new Product();
        product.setProductName(req.getProductName());
        product.setDescription(req.getDescription());
        product.setCategory(req.getCategory());
        product.setPrice(req.getPrice());
        product.setStock(req.getStock());
        product.setUnit(req.getUnit());
        product.setDiscount(req.getDiscount());
        product.setSkuCode(req.getSkuCode());
        product.setOrganic(req.getOrganic()); // ✅ Correct setter name
        product.setImageUrl1(req.getImageUrl1());
        product.setImageUrl2(req.getImageUrl2());
        product.setImageUrl3(req.getImageUrl3());
        product.setStatus(req.getStatus());
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
//        product.setVendor(vendor);
        product.setUpdatedById(req.getVendorId()); // ✅ track who created/updated

        return productRepository.save(product);
    }

    @Override
    public List<Product> findAllProductByVendorId(Long vendorId)
    {
        List<Product> byUpdatedById = productRepository.findByUpdatedById(vendorId);
        return byUpdatedById;
    }

    @Override
    public List<Product> findAllProducts() {
        return productRepository.findAll();
    }


}