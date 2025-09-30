package com.hypergrid.controller;

import com.hypergrid.dto.registerdto.VendorRegisterRequest;
import com.hypergrid.model.Product;
import com.hypergrid.model.Vendor;
import com.hypergrid.service.VendorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.SpringVersion;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vendor")
public class VendorController {

    private static final Logger logger = LoggerFactory.getLogger(VendorController.class);

    private final VendorService vendorService;

    public VendorController(VendorService vendorService) {
        this.vendorService = vendorService;
    }

    @GetMapping("/dashboard")
    public String vendorDashboard() {
        logger.info("Accessing vendor dashboard");
        return "Welcome Vendor!";
    }

    @PostMapping("/register")
    public ResponseEntity<Vendor> registerVendor(@RequestBody VendorRegisterRequest vendor) {
        logger.info("Received request to register vendor: {}", vendor);

        try {
            Vendor vendorRes = vendorService.registerVendor(vendor);
            logger.info("Vendor registered successfully with ID: {}", vendorRes.getVendorId());
            return ResponseEntity.status(HttpStatus.CREATED).body(vendorRes);
        } catch (Exception e) {
            logger.error("Error while registering vendor: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
