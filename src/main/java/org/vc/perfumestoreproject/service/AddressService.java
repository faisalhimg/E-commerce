package org.vc.perfumestoreproject.service;

import org.springframework.stereotype.Service;
import org.vc.perfumestoreproject.entity.Address;
import org.vc.perfumestoreproject.entity.User;
import org.vc.perfumestoreproject.repository.AddressRepository;

import java.util.List;


@Service
public class AddressService {

    private final AddressRepository addressRepository;
    private final UserService userService;

    public AddressService(AddressRepository addressRepository, UserService userService){
        this.addressRepository = addressRepository;
        this.userService = userService;
    }

    // Add Address
    public Address addAddress(Long userId, Address address){

        User user = userService.getUserById(userId);
        address.setUser(user);

        return addressRepository.save(address);
    }

    //Get all Addresses
    public List<Address> getAllAddress(){
        return addressRepository.findAll();
    }

    //Get Single Address
    public Address getAddressById(Long id){
        return addressRepository.findById(id).orElseThrow(()-> new RuntimeException("No Address Found"));
    }

    //Update Address
    public Address updateAddress(Long id, Address updatedAddress){
        Address address = getAddressById(id);
        address.setStreet(updatedAddress.getStreet());
        address.setCity(updatedAddress.getCity());
        address.setProvince(updatedAddress.getProvince());
        address.setPostalCode(updatedAddress.getPostalCode());
        address.setCountry(updatedAddress.getCountry());

        return addressRepository.save(address);
    }

    //Delete Address
    public void deleteAddress(Long id){

        Address address = getAddressById(id);
        addressRepository.delete(address);
    }

}
