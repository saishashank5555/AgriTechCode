package com.hypergrid.controller;


import com.hypergrid.dto.registerdto.AdminRegisterRequest;
import com.hypergrid.dto.registerdto.ProductRegisterRequest;
import com.hypergrid.dto.registerdto.VendorRegisterRequest;
import com.hypergrid.model.*;
import com.hypergrid.repository.AddressRepository;
import com.hypergrid.repository.AdminRepository;
import com.hypergrid.repository.CommonDetailsRepository;
import com.hypergrid.repository.VendorRepository;
import com.hypergrid.service.AdminService;
import com.hypergrid.service.ProductService;
import com.hypergrid.service.VendorService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.List;


@Component
public class DataInitializer implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {

    }

//    private final CommonDetailsRepository commonRepo;
//    private final AddressRepository addressRepo;
//    private final AdminRepository adminRepo;
//    private final VendorRepository vendorRepo;
//
//    private final VendorService vendorService;
//
//    private final ProductService productService;
//
//
//    public DataInitializer(CommonDetailsRepository commonRepo,
//                           AddressRepository addressRepo,
//                           AdminRepository adminRepo,
//                           VendorRepository vendorRepo, VendorService vendorService, ProductService productService) {
//        this.commonRepo = commonRepo;
//        this.addressRepo = addressRepo;
//        this.adminRepo = adminRepo;
//        this.vendorRepo = vendorRepo;
//        this.vendorService = vendorService;
//        this.productService = productService;
//    }
//
//    @Autowired
//    private AdminService adminService;
//
//    @Override
//    @Transactional
//    public void run(String... args) {
//        // Admin user (create its own CommonDetails + Address)
////        CommonDetails adminCommon = new CommonDetails();
////        adminCommon.setFirstName("super");
////        adminCommon.setLastName("Admin");
////        adminCommon.setEmail("admin@hypergrid.com");
////        adminCommon.setActive(true);
////        adminCommon.setRole(Role.ROLE_ADMIN);
////        adminCommon.setCreatedAt(LocalDateTime.now());
////        CommonDetails commonDetails = commonRepo.save(adminCommon);
////        System.err.println(commonDetails.toString());
//
////        Address adminAddress = new Address();
////        adminAddress.setLine1("123 Admin Street");
////        adminAddress.setCreatedAt(LocalDateTime.now());
////        Address address = addressRepo.save(adminAddress);
////        System.err.println(address);
////
////        Admin admin = new Admin();
////        admin.setAssignedRegion("South Zone");
////        admin.setCommonDetails(adminCommon);
////        admin.setAddress(adminAddress);
////        Admin admin1 = adminRepo.save(admin);
////        System.err.println(admin1);
////
////        System.out.println("Admin saved -> adminId=" + admin.getAdminId()
////                + ", commonId=" + adminCommon.getCommonId()
////                + ", addressId=" + adminAddress.getAddressId());
//
//
//
//
//
//            AdminRegisterRequest dto = new AdminRegisterRequest();
//
//            // ----- CommonDetails fields -----
//            dto.setFirstName("Super");
//            dto.setLastName("Admin");
//            dto.setEmail("admin@hypergrid.com");
//            dto.setMobile("9999999999");
//            dto.setPassword("admin@123");
//            dto.setPreferredLanguage("EN");
//            dto.setRole(Role.ROLE_ADMIN);
//
//            // ----- Address fields -----
//            dto.setLine1("123 Admin Street");
//            dto.setVillage("Central");
//            dto.setDistrict("Metro");
//            dto.setState("Karnataka");
//            dto.setPincode("560001");
//            dto.setPrimary(true);
//            dto.setAddressType("Office");
//            dto.setLandmark("HQ Tower");
//
//            // ----- Admin fields -----
//            dto.setAssignedRegion("South Zone");
//            dto.setAccessLevel("HIGH");
//            dto.setPermissions("ALL");
//            dto.setDepartment("Management");
//            dto.setRegion("Bangalore");
//
//            // Call service layer
//            Admin savedAdmin = adminService.registerAdmin(dto);
//   //     System.err.println("=========================================================");
//            System.out.println("Saved Admin Service OutPut: " + savedAdmin);
//   //     System.out.println("=========================================================");
//
//
//   //     System.out.println("========= VENDOR DETAILS =====================");
//
//
//        // Vendor user (create its own CommonDetails + Address)
//        CommonDetails vendorCommon = new CommonDetails();
//        vendorCommon.setFirstName("Vendor");
//        vendorCommon.setLastName("One");
//        vendorCommon.setEmail("vendor@hypergrid.com");
//        vendorCommon.setRole(Role.ROLE_VENDOR);
//        vendorCommon.setCreatedAt(LocalDateTime.now());
//        vendorCommon = commonRepo.save(vendorCommon);
//
//     //   System.out.println(vendorCommon);
//
//        Address vendorAddress = new Address();
//        vendorAddress.setLine1("123 Market Road");
//        vendorAddress = addressRepo.save(vendorAddress);
//        System.out.println(vendorAddress);
//
//        Vendor vendor = new Vendor();
//        vendor.setBusinessName("Agri Mart");
//        vendor.setCommonDetails(vendorCommon);
//        vendor.setAddress(vendorAddress);
//        vendor = vendorRepo.save(vendor);
//      //  System.out.println(vendor);
//
////        System.out.println("Vendor saved -> vendorId=" + vendor.getVendorId()
////                + ", commonId=" + vendorCommon.getCommonId()
////                + ", addressId=" + vendorAddress.getAddressId());
//
//
//        VendorRegisterRequest vendorRequest = new VendorRegisterRequest();
//
//        // --- CommonDetails ---
//        vendorRequest.setFirstName("Ravi");
//        vendorRequest.setLastName("Kumar");
//        vendorRequest.setEmail("ravi.kumar@example.com");
//        vendorRequest.setMobile("9876543210");
//        vendorRequest.setPassword("password123");
//        vendorRequest.setPreferredLanguage("English");
//
//        // --- Address ---
//        vendorRequest.setLine1("123 Main Street");
//        vendorRequest.setVillage("Green Village");
//        vendorRequest.setDistrict("Hyderabad");
//        vendorRequest.setState("Telangana");
//        vendorRequest.setPincode("500001");
//        vendorRequest.setPrimary(true);
//        vendorRequest.setAddressType("Business");
//        vendorRequest.setLandmark("Near City Mall");
//
//        // --- Vendor ---
//        vendorRequest.setBusinessName("Ravi Agro Products");
//        vendorRequest.setBusinessType("Distributor");
//        vendorRequest.setRegistrationNumber("REG12345");
//        vendorRequest.setCertifications("Organic");
//        vendorRequest.setGstNumber("36ABCDE1234F1Z5");
//        vendorRequest.setBankDetails("SBI-123456789012");
//        vendorRequest.setWarehouseFacilities("Hyderabad Storage Unit");
//        vendorRequest.setDeliveryTieUps("Local Logistics Co.");
//
//        // Call your service layer
//        Vendor vendor1 = vendorService.registerVendor(vendorRequest);
//
//        //System.out.println("✅ Sample vendor created via registerVendor() service"+vendor1);
//
//       // System.out.println("*****+++++ Product Adding +++++++********");
//        ProductRegisterRequest req = new ProductRegisterRequest();
//        req.setVendorId(1L); // must be an existing vendorId in DB
//        req.setProductName("Mango...........");
//        req.setDescription("Fresh and juicy organic mangoes");
//        req.setCategory("Fruits");
//        req.setPrice(120.0);
//        req.setStock(50);
//        req.setUnit("kg");
//        req.setDiscount(10.0);
//        req.setSkuCode("MNG-001");
//        req.setOrganic(true);
//        req.setImageUrl1("https://example.com/mango1.jpg");
//        req.setImageUrl2("https://example.com/mango2.jpg");
//        req.setImageUrl3("https://example.com/mango3.jpg");
//        req.setStatus("ACTIVE");
//
//       productService.addProduct(req);
//
//        ProductRegisterRequest req2 = new ProductRegisterRequest();
//        req2.setVendorId(1L); // must be an existing vendorId in DB
//        req2.setProductName("apple..........");
//        req2.setDescription("Fresh and juicy organic mangoes");
//        req2.setCategory("Fruits");
//        req2.setPrice(120.0);
//        req2.setStock(50);
//        req2.setUnit("kg");
//        req2.setDiscount(10.0);
//        req2.setSkuCode("MNG-001");
//        req2.setOrganic(true);
//        req2.setImageUrl1("https://example.com/mango1.jpg");
//        req2.setImageUrl2("https://example.com/mango2.jpg");
//        req2.setImageUrl3("https://example.com/mango3.jpg");
//        req2.setStatus("ACTIVE");
//
//        productService.addProduct(req2);
//
//       // System.out.println("Product OutPut Form Service : "+product.toString());
//        List<Product> allProductByVendorId = productService.findAllProductByVendorId(1L);
//
//    for(Product product1 : allProductByVendorId)
//    {
//        System.err.println(product1.toString());
//    }
//    }
}