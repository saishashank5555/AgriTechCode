package com.hypergrid.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vendors")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Vendor implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vendor_id")
    @EqualsAndHashCode.Include
    private Long vendorId;

    @Column(name = "business_name")
    private String businessName;

    @Column(name = "business_type")
    private String businessType;

    @Column(name = "registration_number")
    private String registrationNumber;

    private String certifications;
    @Column(name = "gst_number")
    private String gstNumber;
    @Column(name = "bank_details")
    private String bankDetails;
    @Column(name = "warehouse_facilities")
    private String warehouseFacilities;
    @Column(name = "delivery_tieups")
    private String deliveryTieUps;

//    private LocalDateTime createdAt;
//    private LocalDateTime updatedAt;
    private Boolean isActive;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "common_id", referencedColumnName = "common_id", unique = true)
    private CommonDetails commonDetails;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "address_id", referencedColumnName = "address_id")
    private Address address;


    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Product> products = new ArrayList<>();
    public Vendor() {
    }

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getCertifications() {
        return certifications;
    }

    public void setCertifications(String certifications) {
        this.certifications = certifications;
    }

    public String getGstNumber() {
        return gstNumber;
    }

    public void setGstNumber(String gstNumber) {
        this.gstNumber = gstNumber;
    }

    public String getBankDetails() {
        return bankDetails;
    }

    public void setBankDetails(String bankDetails) {
        this.bankDetails = bankDetails;
    }

    public String getWarehouseFacilities() {
        return warehouseFacilities;
    }

    public void setWarehouseFacilities(String warehouseFacilities) {
        this.warehouseFacilities = warehouseFacilities;
    }

    public String getDeliveryTieUps() {
        return deliveryTieUps;
    }

    public void setDeliveryTieUps(String deliveryTieUps) {
        this.deliveryTieUps = deliveryTieUps;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public CommonDetails getCommonDetails() {
        return commonDetails;
    }

    public void setCommonDetails(CommonDetails commonDetails) {
        this.commonDetails = commonDetails;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    @Override
    public String toString() {
        return "Vendor{" +
                "vendorId=" + vendorId +
                ", businessName='" + businessName + '\'' +
                ", businessType='" + businessType + '\'' +
                ", registrationNumber='" + registrationNumber + '\'' +
                ", certifications='" + certifications + '\'' +
                ", gstNumber='" + gstNumber + '\'' +
                ", bankDetails='" + bankDetails + '\'' +
                ", warehouseFacilities='" + warehouseFacilities + '\'' +
                ", deliveryTieUps='" + deliveryTieUps + '\'' +
                ", isActive=" + isActive +
                ", commonDetails=" + commonDetails +
                ", address=" + address +
                ", products=" + products +
                '}';
    }
}
