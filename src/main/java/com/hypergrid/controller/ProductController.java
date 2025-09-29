package com.hypergrid.controller;

import com.hypergrid.dto.registerdto.ProductRegisterRequest;
import com.hypergrid.dto.registerdto.responsedto.ProductResponse;
import com.hypergrid.model.Product;
import com.hypergrid.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendor/product")
public class ProductController
{

    @Autowired
    private ProductService productService;

    @GetMapping("/welcome")
    public String sampleProduct()
    {
        return "Welcome to Product Controller";
    }

    @PostMapping("/addProduct")
    public ResponseEntity<Product> addProduct(@RequestBody ProductRegisterRequest productRegisterRequest)
    {
        Product product = productService.addProduct(productRegisterRequest);
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }

    @GetMapping("/selectAllProductByVendorId/{vendorId}")
    public ResponseEntity<List<Product>> selectListOfProductByVendorId(@PathVariable Long vendorId)
    {
        ProductResponse productResponse = new ProductResponse();
        List<Product> listOfProductByVendorId = productService.findAllProductByVendorId(vendorId);
        return ResponseEntity.status(HttpStatus.OK).body(listOfProductByVendorId);
    }

    @GetMapping("/findAllProducts")
    public ResponseEntity<?> findAllProducts()
    {
        return ResponseEntity.status(HttpStatus.OK).body(productService.findAllProducts());
    }
}