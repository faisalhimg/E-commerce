package org.vc.perfumestoreproject.service;

/**
 * @author Faisal Ibrahim
 * @version 1.0
 * @license Faisal Ibrahim
 * @email
 * @since 2026-12-20
 */

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.vc.perfumestoreproject.entity.Vendor;
import org.vc.perfumestoreproject.repository.VendorRepository;

import java.util.List;

@Service
public class VendorService {

    private final VendorRepository vendorRepository;

    public VendorService(VendorRepository vendorRepository) {
        this.vendorRepository = vendorRepository;
    }

    @Transactional
    public Vendor addVendor(Vendor newVendor) {
        //check if vendor exists by name or email
        if (vendorRepository.existsByName(newVendor.getName())) {
            throw new RuntimeException("Vendor name already exists: " + newVendor.getName());
        }
        if (vendorRepository.existsByEmail(newVendor.getEmail())) {
            throw new RuntimeException("Vendor email already exists: " + newVendor.getEmail());
        }
        Vendor vendor = new Vendor(
                newVendor.getName(),
                newVendor.getContactName(),
                newVendor.getEmail(),
                newVendor.getPhone(),
                newVendor.getAddress()
        );
        return vendorRepository.save(vendor);
    }

    //Get All vendors
    public List<Vendor> getAllVendors() {
        return vendorRepository.findAll();
    }

    public Vendor getVendorById(Long id) {
        return vendorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vendor not found: " + id));
    }

    @Transactional
    public Vendor updateVendor(Long id, Vendor updated) {
        Vendor vendor = getVendorById(id);
        if (updated.getName() != null) vendor.setName(updated.getName());
        if (updated.getContactName() != null) vendor.setContactName(updated.getContactName());
        if (updated.getEmail() != null) vendor.setEmail(updated.getEmail());
        if (updated.getPhone() != null) vendor.setPhone(updated.getPhone());
        if (updated.getAddress() != null) vendor.setAddress(updated.getAddress());
        return vendorRepository.save(vendor);
    }


    @Transactional
    public void deleteVendor(Long id){
        Vendor vendor = getVendorById(id);
        vendorRepository.delete(vendor);
    }
}

