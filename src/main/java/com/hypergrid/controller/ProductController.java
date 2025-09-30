package com.hypergrid.controller;

import com.hypergrid.dto.registerdto.ProductRegisterRequest;
import com.hypergrid.dto.registerdto.responsedto.ProductResponse;
import com.hypergrid.model.Product;
import com.hypergrid.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendor/product")
public class ProductController {

    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

    @Autowired
    private ProductService productService;

    @GetMapping("/welcome")
    public String sampleProduct() {
        logger.info("Accessed /welcome endpoint");
        return "Welcome to Product Controller";
    }

    @PostMapping("/addProduct")
    public ResponseEntity<Product> addProduct(@RequestBody ProductRegisterRequest productRegisterRequest) {
        logger.info("Received request to add product: {}", productRegisterRequest);
        Product product = productService.addProduct(productRegisterRequest);
        logger.info("Product added successfully with ID: {}", product.getProductId());
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }

    @GetMapping("/selectAllProductByVendorId/{vendorId}")
    public ResponseEntity<List<Product>> selectListOfProductByVendorId(@PathVariable Long vendorId) {
        logger.info("Fetching products for vendorId: {}", vendorId);
        List<Product> listOfProductByVendorId = productService.findAllProductByVendorId(vendorId);
        logger.info("Found {} products for vendorId {}", listOfProductByVendorId.size(), vendorId);
        return ResponseEntity.status(HttpStatus.OK).body(listOfProductByVendorId);
    }

    @GetMapping("/findAllProducts")
    public ResponseEntity<?> findAllProducts() {
        logger.info("Fetching all products");
        List<Product> allProducts = productService.findAllProducts();
        logger.info("Found {} products in total", allProducts.size());
        return ResponseEntity.status(HttpStatus.OK).body(allProducts);
    }
}