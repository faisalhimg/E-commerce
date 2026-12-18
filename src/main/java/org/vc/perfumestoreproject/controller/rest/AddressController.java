package org.vc.perfumestoreproject.controller.rest;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.vc.perfumestoreproject.entity.Address;
import org.vc.perfumestoreproject.service.AddressService;
import org.vc.perfumestoreproject.service.UserService;

import java.util.List;

@RestController()
@RequestMapping("/api")
public class AddressController {

    private final AddressService addressService;
    private final UserService userService;

    public AddressController(AddressService addressService, UserService userService){
        this.addressService = addressService;
        this.userService = userService;
    }

    //POST: Add Address
    @PostMapping("/users/{userId}/address")
    public Address address(
            @PathVariable Long userId,
            @RequestBody Address address){
        return addressService.addAddress(userId, address);
    }

    //GET: Retrieved all addresses
    @GetMapping("/users/address")
    public List<Address> getAllAddresses(){
        return addressService.getAllAddress();
    }

    //GET: Using PathVariable
    @GetMapping("/users/address/{id}")
    public Address getAddress(@PathVariable Long id){
        return addressService.getAddressById(id);
    }

    //PUT: Update Address
    @PutMapping("/users/address/{id}")
    public ResponseEntity<Address> updateAddress(
            @PathVariable Long id,
            @RequestBody Address updatedAddress){
        Address address = addressService.updateAddress(id, updatedAddress);
        return ResponseEntity.ok(address);
    }

    //DELETE: Remove address
    @DeleteMapping("/users/address/{id}")
    public ResponseEntity<Void> deleteAddress(@PathVariable Long id){

        addressService.deleteAddress(id);
        return ResponseEntity.noContent().build();
    }




}
