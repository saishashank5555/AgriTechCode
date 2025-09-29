package com.hypergrid.dto.registerdto;

import com.hypergrid.model.Role;
import lombok.Data;
import lombok.ToString;

public class AdminRegisterRequest {

    // -------- CommonDetails fields --------
    private String firstName;
    private String lastName;
    private String email;
    private String mobile;
    private String password;
    private String preferredLanguage;
    private Role role;

    // -------- Address fields --------
    private String line1;
    private String village;
    private String district;
    private String state;
    private String pincode;
    private Boolean isPrimary;
    private String addressType;
    private String landmark;

    // -------- Admin fields --------
    private String assignedRegion;
    private String accessLevel;
    private String permissions;
    private String department;
    private String region;

    public AdminRegisterRequest() {
    }

    public AdminRegisterRequest(String firstName, String lastName, String email, String mobile, String password, String preferredLanguage, Role role, String line1, String village, String district, String state, String pincode, Boolean isPrimary, String addressType, String landmark, String assignedRegion, String accessLevel, String permissions, String department, String region) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.mobile = mobile;
        this.password = password;
        this.preferredLanguage = preferredLanguage;
        this.role = role;
        this.line1 = line1;
        this.village = village;
        this.district = district;
        this.state = state;
        this.pincode = pincode;
        this.isPrimary = isPrimary;
        this.addressType = addressType;
        this.landmark = landmark;
        this.assignedRegion = assignedRegion;
        this.accessLevel = accessLevel;
        this.permissions = permissions;
        this.department = department;
        this.region = region;
    }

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

    public String getAssignedRegion() {
        return assignedRegion;
    }

    public void setAssignedRegion(String assignedRegion) {
        this.assignedRegion = assignedRegion;
    }

    public String getAccessLevel() {
        return accessLevel;
    }

    public void setAccessLevel(String accessLevel) {
        this.accessLevel = accessLevel;
    }

    public String getPermissions() {
        return permissions;
    }

    public void setPermissions(String permissions) {
        this.permissions = permissions;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    @Override
    public String toString() {
        return "AdminRegisterRequest{" +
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
                ", assignedRegion='" + assignedRegion + '\'' +
                ", accessLevel='" + accessLevel + '\'' +
                ", permissions='" + permissions + '\'' +
                ", department='" + department + '\'' +
                ", region='" + region + '\'' +
                '}';
    }
}
