package com.hypergrid.service;

import com.hypergrid.dto.registerdto.AdminRegisterRequest;
import com.hypergrid.model.Admin;

public interface AdminService
{
    public Admin registerAdmin(AdminRegisterRequest adminRegisterRequest);
}
