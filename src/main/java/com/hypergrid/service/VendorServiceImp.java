package com.hypergrid.service;

import com.hypergrid.dto.registerdto.VendorRegisterRequest;
import com.hypergrid.model.Address;
import com.hypergrid.model.CommonDetails;
import com.hypergrid.model.Vendor;
import com.hypergrid.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VendorServiceImp implements VendorService
{

    @Autowired
    private CommonDetailsRepository commonDetailsRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private VendorRepository vendorRepository;

    @Autowired
    private ProductRepository productRepository;

   private final static Logger logger = LoggerFactory.getLogger(VendorServiceImp.class);

    @Override
    public Vendor registerVendor(VendorRegisterRequest vendorRegisterRequest) {

        logger.info("Received request to register vendor: {}", vendorRegisterRequest);


        try {
            // -------- 1. Create CommonDetails --------
            CommonDetails common = new CommonDetails();
            common.setFirstName(vendorRegisterRequest.getFirstName());
            common.setLastName(vendorRegisterRequest.getLastName());
            common.setEmail(vendorRegisterRequest.getEmail());
            common.setMobile(vendorRegisterRequest.getMobile());
            common.setPassword(vendorRegisterRequest.getPassword()); // (encrypt later)
            common.setPreferredLanguage(vendorRegisterRequest.getPreferredLanguage());
            common.setRole(vendorRegisterRequest.getRole());
            common.setActive(true);
            common.setCreatedAt(LocalDateTime.now());
            common.setUpdatedAt(LocalDateTime.now());
            common.setDeleted(false);

            CommonDetails savedCommon = commonDetailsRepository.save(common);

            // -------- 2. Create Address --------
            Address address = new Address();
            address.setLine1(vendorRegisterRequest.getLine1());
            address.setVillage(vendorRegisterRequest.getVillage());
            address.setDistrict(vendorRegisterRequest.getDistrict());
            address.setState(vendorRegisterRequest.getState());
            address.setPincode(vendorRegisterRequest.getPincode());
            address.setPrimary(vendorRegisterRequest.getPrimary());
            address.setAddressType(vendorRegisterRequest.getAddressType());
            address.setLandmark(vendorRegisterRequest.getLandmark());
            address.setCreatedAt(LocalDateTime.now());
            //address.setCommon(savedCommon);

            Address savedAddress = addressRepository.save(address);

            // -------- 3. Create Vendor --------
            Vendor vendor = new Vendor();
            vendor.setBusinessName(vendorRegisterRequest.getBusinessName());
            vendor.setBusinessType(vendorRegisterRequest.getBusinessType());
            vendor.setRegistrationNumber(vendorRegisterRequest.getRegistrationNumber());
            vendor.setCertifications(vendorRegisterRequest.getCertifications());
            vendor.setGstNumber(vendorRegisterRequest.getGstNumber());
            vendor.setBankDetails(vendorRegisterRequest.getBankDetails());
            vendor.setWarehouseFacilities(vendorRegisterRequest.getWarehouseFacilities());
            vendor.setDeliveryTieUps(vendorRegisterRequest.getDeliveryTieUps());
            vendor.setActive(vendorRegisterRequest.getActive() != null ? vendorRegisterRequest.getActive() : true);

            vendor.setCommonDetails(savedCommon);
            vendor.setAddress(savedAddress);

            Vendor savedVendor = vendorRepository.save(vendor);

            logger.info("Vendor registered successfully: {}", savedVendor);
            return savedVendor;
        } catch (Exception e) {
            logger.error("Error occurred while registering vendor: {}", e.getMessage());
        }
        return null;
    }

    @Override
    public Vendor getVendorById(Long vendorId) {

        logger.info("Fetching vendor with ID: {}", vendorId);
        try {
            return vendorRepository.findById(vendorId).orElse(null);
        } catch (Exception e) {
            logger.error("Error fetching vendor with ID {}: {}", vendorId, e.getMessage());
            return null;
        }
    }

    @Override
    public List<Vendor> getAllVendors() {
        logger.info("Fetching all vendors");
        try {
            return vendorRepository.findAll();
        } catch (Exception e) {
            logger.error("Error fetching all vendors: {}", e.getMessage());
            return null;
        }
    }
}
