package com.hypergrid.service;

import com.hypergrid.dto.registerdto.VendorRegisterRequest;
import com.hypergrid.model.Product;
import com.hypergrid.model.Vendor;

public interface VendorService
{
    public Vendor registerVendor(VendorRegisterRequest vendorRegisterRequest);
}
