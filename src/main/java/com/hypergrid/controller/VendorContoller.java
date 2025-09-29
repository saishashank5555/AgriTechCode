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

@RestController
@RequestMapping("/vendor")
public class VendorContoller {

    @Autowired
    private VendorService vendorService;

    @GetMapping("/dashboard")
    public String vendorDashboard() {
        return "Welcome Vendor!";
    }

    @PostMapping("/regsiter")
    public ResponseEntity<Vendor> registerVendor(@RequestBody VendorRegisterRequest vendor)
    {
        Vendor vendorRes = vendorService.registerVendor(vendor);
        return ResponseEntity.status(HttpStatus.OK).body(vendorRes);
    }

    


}