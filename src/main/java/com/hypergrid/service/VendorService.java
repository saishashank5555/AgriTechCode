package com.hypergrid.service;

import com.hypergrid.dto.registerdto.VendorRegisterRequest;
import com.hypergrid.model.Product;
import com.hypergrid.model.Vendor;

import java.util.List;

public interface VendorService
{
    public Vendor registerVendor(VendorRegisterRequest vendorRegisterRequest);

    Vendor getVendorById(Long vendorId);

    List<Vendor> getAllVendors();
}
