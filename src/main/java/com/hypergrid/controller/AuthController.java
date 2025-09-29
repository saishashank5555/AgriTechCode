package com.hypergrid.controller;

import com.hypergrid.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AdminRepository adminRepository;
    public AuthController(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }





}