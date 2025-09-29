package com.hypergrid.controller;

import com.hypergrid.model.Vendor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/smaple")
public class sampleController
{
    @GetMapping("/get")
    public String get()
    {
        return "Welcome To Agri Tech";
    }



}