package com.hypergrid.service;

import com.hypergrid.dto.registerdto.AdminRegisterRequest;
import com.hypergrid.model.Address;
import com.hypergrid.model.Admin;
import com.hypergrid.model.CommonDetails;
import com.hypergrid.repository.AddressRepository;
import com.hypergrid.repository.AdminRepository;
import com.hypergrid.repository.CommonDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AdminServiceImp implements AdminService
{

    @Autowired
    private AdminRepository adminRepo;

    @Autowired
    private CommonDetailsRepository commonDetailsRepository;


    @Autowired
    private AddressRepository addressRepository;

    @Override
    public Admin registerAdmin(AdminRegisterRequest adminRegisterRequest) {
        // ---- Create CommonDetails ----
        CommonDetails common = new CommonDetails();
        common.setFirstName(adminRegisterRequest.getFirstName());
        common.setLastName(adminRegisterRequest.getLastName());
        common.setEmail(adminRegisterRequest.getEmail());
        common.setMobile(adminRegisterRequest.getMobile());
        common.setPassword(adminRegisterRequest.getPassword());
        common.setPreferredLanguage(adminRegisterRequest.getPreferredLanguage());
        common.setRole(adminRegisterRequest.getRole());
        common.setStatus("ACTIVE");
        common.setActive(true);
        common.setCreatedAt(LocalDateTime.now());
        common.setUpdatedAt(LocalDateTime.now());
        common.setDeleted(false);
        common = commonDetailsRepository.save(common);

        // ---- Create Address ----
        Address address = new Address();
        address.setLine1(adminRegisterRequest.getLine1());
        address.setVillage(adminRegisterRequest.getVillage());
        address.setDistrict(adminRegisterRequest.getDistrict());
        address.setState(adminRegisterRequest.getState());
        address.setPincode(adminRegisterRequest.getPincode());
        address.setPrimary(adminRegisterRequest.getPrimary());
        address.setAddressType(adminRegisterRequest.getAddressType());
        address.setLandmark(adminRegisterRequest.getLandmark());
        address.setCreatedAt(LocalDateTime.now());
        address.setUpdatedAt(LocalDateTime.now());
       // address.setCommon(common);   // Link to CommonDetails
        address.setPrimary(true);
        address=addressRepository.save(address);


        // ---- Create Admin ----
        Admin admin = new Admin();
        admin.setAssignedRegion(adminRegisterRequest.getAssignedRegion());
        admin.setAccessLevel(adminRegisterRequest.getAccessLevel());
        admin.setPermissions(adminRegisterRequest.getPermissions());
        admin.setDepartment(adminRegisterRequest.getDepartment());
        admin.setRegion(adminRegisterRequest.getRegion());
        admin.setStatus("ACTIVE");
        admin.setCommonDetails(common);
        admin.setAddress(address);

        // ---- Save and return ----
      return adminRepo.save(admin);
    }
}