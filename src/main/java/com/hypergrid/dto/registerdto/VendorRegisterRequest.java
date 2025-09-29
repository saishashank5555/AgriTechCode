package com.hypergrid.dto.registerdto;

import com.hypergrid.model.Role;

public class VendorRegisterRequest {

    // ---------- CommonDetails fields ----------
    private String firstName;
    private String lastName;
    private String email;
    private String mobile;
    private String password;
    private String preferredLanguage;
    private Role role;  // ROLE_VENDOR

    // ---------- Address fields ----------
    private String line1;
    private String village;
    private String district;
    private String state;
    private String pincode;
    private Boolean isPrimary;
    private String addressType;
    private String landmark;

    // ---------- Vendor fields ----------
    private String businessName;
    private String businessType;          // dealer / distributor / manufacturer
    private String registrationNumber;    // Govt Registration / License No.
    private String certifications;        // Organic, Fair Trade, etc.
    private String gstNumber;
    private String bankDetails;
    private String warehouseFacilities;   // optional
    private String deliveryTieUps;        // optional

    private Boolean isActive;
//
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPreferredLanguage() {
        return preferredLanguage;
    }

    public void setPreferredLanguage(String preferredLanguage) {
        this.preferredLanguage = preferredLanguage;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getLine1() {
        return line1;
    }

    public void setLine1(String line1) {
        this.line1 = line1;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public Boolean getPrimary() {
        return isPrimary;
    }

    public void setPrimary(Boolean primary) {
        isPrimary = primary;
    }

    public String getAddressType() {
        return addressType;
    }

    public void setAddressType(String addressType) {
        this.addressType = addressType;
    }

    public String getLandmark() {
        return landmark;
    }

    public void setLandmark(String landmark) {
        this.landmark = landmark;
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

    @Override
    public String toString() {
        return "VendorRegisterRequest{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", mobile='" + mobile + '\'' +
                ", password='" + password + '\'' +
                ", preferredLanguage='" + preferredLanguage + '\'' +
                ", role=" + role +
                ", line1='" + line1 + '\'' +
                ", village='" + village + '\'' +
                ", district='" + district + '\'' +
                ", state='" + state + '\'' +
                ", pincode='" + pincode + '\'' +
                ", isPrimary=" + isPrimary +
                ", addressType='" + addressType + '\'' +
                ", landmark='" + landmark + '\'' +
                ", businessName='" + businessName + '\'' +
                ", businessType='" + businessType + '\'' +
                ", registrationNumber='" + registrationNumber + '\'' +
                ", certifications='" + certifications + '\'' +
                ", gstNumber='" + gstNumber + '\'' +
                ", bankDetails='" + bankDetails + '\'' +
                ", warehouseFacilities='" + warehouseFacilities + '\'' +
                ", deliveryTieUps='" + deliveryTieUps + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}
