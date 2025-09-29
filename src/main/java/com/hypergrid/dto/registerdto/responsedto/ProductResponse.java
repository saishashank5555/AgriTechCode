package com.hypergrid.dto.registerdto.responsedto;

import com.hypergrid.model.Address;
import com.hypergrid.model.CommonDetails;
import com.hypergrid.model.Vendor;

import java.util.ArrayList;
import java.util.List;

public class ProductResponse
{
    Vendor vendor;
    CommonDetails commonDetails;

    Address address;

    List<Process> products = new ArrayList<>();

    public CommonDetails getCommonDetails() {
        return commonDetails;
    }

    public void setCommonDetails(CommonDetails commonDetails) {
        this.commonDetails = commonDetails;
    }

    public List<Process> getProducts() {
        return products;
    }

    public void setProducts(List<Process> products) {
        this.products = products;
    }

    public Vendor getVendor() {
        return vendor;
    }

    public void setVendor(Vendor vendor) {
        this.vendor = vendor;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "ProductResponse{" +
                "vendor=" + vendor +
                ", commonDetails=" + commonDetails +
                ", address=" + address +
                ", products=" + products +
                '}';
    }
}
