package com.hypergrid.controller;

import com.hypergrid.dto.registerdto.AdminRegisterRequest;
import com.hypergrid.model.Admin;
import com.hypergrid.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private static final Logger logger = LoggerFactory.getLogger(AdminController.class);

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/dashboard")
    public String adminDashboard() {
        logger.info("Accessing admin dashboard");
        return "Welcome Admin!";
    }

    @PostMapping("/adminRegister")
    public ResponseEntity<?> registerAdmin(@RequestBody AdminRegisterRequest adminRegisterRequest) {
        logger.info("Received request to register admin: {}", adminRegisterRequest);

        try {
            Admin admin = adminService.registerAdmin(adminRegisterRequest);
            if (admin != null) {
                logger.info("Admin registered successfully with ID: {}", admin.getAdminId());
                return ResponseEntity.status(HttpStatus.CREATED).body(admin);
            } else {
                logger.warn("Admin registration failed for request: {}", adminRegisterRequest);
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Not Registered");
            }
        } catch (Exception e) {
            logger.error("Error while registering admin: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error occurred");
        }
    }
}