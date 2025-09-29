package com.hypergrid.controller;

import com.hypergrid.dto.registerdto.AdminRegisterRequest;
import com.hypergrid.model.Admin;
import com.hypergrid.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;


    @GetMapping("/dashboard")
    public String adminDashboard() {
        return "Welcome Admin!";
    }

    @PostMapping("/adminRegister")
    public ResponseEntity<?> regsiterAdmin(@RequestBody AdminRegisterRequest adminRegisterRequest)
    {
        Admin admin = adminService.registerAdmin(adminRegisterRequest);
        if (admin != null)
        {
            return ResponseEntity.status(HttpStatus.CREATED).body(admin);
        }else {
            return ResponseEntity.status(HttpStatus.valueOf("Not Registered")).body("Not Regsitered");
        }
    }
}