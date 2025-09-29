package com.hypergrid.model;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Entity
@Table(name = "admins")
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "admin_id")
    @EqualsAndHashCode.Include
    private Long adminId;

    @Column(name = "assigned_region")
    private String assignedRegion;

    @Column(name = "access_level")
    private String accessLevel;

    private String permissions;
    private String department;
    private String region;
    private String status;

    // ensure uniqueness if you want one CommonDetails per Admin at DB level
    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "common_id", referencedColumnName = "common_id", unique = true)
    private CommonDetails commonDetails;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "address_id", referencedColumnName = "address_id")
    private Address address;



    public Admin() {
    }
    public Long getAdminId() {
        return adminId;
    }

    public void setAdminId(Long adminId) {
        this.adminId = adminId;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    @Override
    public String toString() {
        return "Admin{" +
                "adminId=" + adminId +
                ", assignedRegion='" + assignedRegion + '\'' +
                ", accessLevel='" + accessLevel + '\'' +
                ", permissions='" + permissions + '\'' +
                ", department='" + department + '\'' +
                ", region='" + region + '\'' +
                ", status='" + status + '\'' +
                ", commonDetails=" + commonDetails +
                ", address=" + address +
                '}';
    }
}
