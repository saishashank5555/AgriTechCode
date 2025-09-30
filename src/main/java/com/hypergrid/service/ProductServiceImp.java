package com.hypergrid.service;

import com.hypergrid.dto.registerdto.ProductRegisterRequest;
import com.hypergrid.model.Product;
import com.hypergrid.model.Vendor;
import com.hypergrid.repository.ProductRepository;
import com.hypergrid.repository.VendorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

   private final static Logger  logger=LoggerFactory.getLogger(ProductServiceImp.class);

    @Override
    public Product addProduct(ProductRegisterRequest req) {
       try
       {
           logger.info("Received request to add product: {}", req);
           // Fetch Vendor by ID
           Vendor vendor = vendorRepository.findById(req.getVendorId())
                   .orElseThrow(() -> new RuntimeException("Vendor not found"));
           logger.info("Vendor Found: {}", vendor);

           Product product = new Product();
           product.setProductName(req.getProductName());
           product.setDescription(req.getDescription());
           product.setCategory(req.getCategory());
           product.setPrice(req.getPrice());
           product.setStock(req.getStock());
           product.setUnit(req.getUnit());
           product.setDiscount(req.getDiscount());
           product.setSkuCode(req.getSkuCode());
           product.setOrganic(req.getOrganic());
           product.setImageUrl1(req.getImageUrl1());
           product.setImageUrl2(req.getImageUrl2());
           product.setImageUrl3(req.getImageUrl3());
           product.setStatus(req.getStatus());
           product.setCreatedAt(LocalDateTime.now());
           product.setUpdatedAt(LocalDateTime.now());
           product.setVendor(vendor);
           product.setUpdatedById(req.getVendorId());
           Product save = productRepository.save(product);
           logger.info("Product saved successfully: {}", save);
           return save;
       }
       catch (Exception e)
       {
           logger.error("Error adding product: {}", e.getMessage());
           throw new RuntimeException("Error adding product", e);
       }
    }

    @Override
    public List<Product> findAllProductByVendorId(Long vendorId)
    {
        logger.info("Fetching products for vendor ID: {}", vendorId);
        try {
            List<Product> byUpdatedById = productRepository.findByUpdatedById(vendorId);
            return byUpdatedById;
        }catch (Exception e)
        {
            logger.error("Error fetching products for vendor ID {}: {}", vendorId, e.getMessage());
            throw new RuntimeException("Error fetching products for vendor ID " + vendorId, e);
        }

    }

    @Override
    public List<Product> findAllProducts() {
        try {
            return productRepository.findAll();
        }catch (Exception e)
        {
            logger.error("Error fetching all products: {}", e.getMessage());
            throw new RuntimeException("Error fetching all products", e);
        }

    }
}