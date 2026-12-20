package org.vc.perfumestoreproject.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.vc.perfumestoreproject.entity.Address;
import org.vc.perfumestoreproject.entity.User;
import org.vc.perfumestoreproject.repository.AddressRepository;
import org.vc.perfumestoreproject.repository.UserRepository;

import java.util.List;


@Service
public class UserService {

    private final UserRepository userRepository;
    private final AddressRepository addressRepository;

    public UserService(UserRepository userRepository, AddressRepository addressRepository) {
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
    }

    //Add User
    public void addUser(User user){
        userRepository.save(user);
    }

    //Get All Users
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    //Get single user
    public User getUserById(Long id){
        return userRepository.findById(id).orElseThrow(()-> new RuntimeException("No user found"));
    }

    //Remove user
    public void deleteUser(Long id){
        User user = getUserById(id);

        //Check if user has address
        if(addressRepository.existsByUser(user)){
            throw new RuntimeException("Cannot delete user with address associated to him/her");
        }
        userRepository.delete(user);
    }

    //Update User
    @Transactional
    public User updateUser(Long id, User updatedInfo){

        User user = getUserById(id);
        user.setLastName(updatedInfo.getLastName());
        user.setFirstName(updatedInfo.getFirstName());
        user.setEmail(updatedInfo.getEmail());
        user.setPassword(updatedInfo.getPassword());
        user.setPhone(updatedInfo.getPhone());
        user.setRole(updatedInfo.getRole());

        return userRepository.save(user);
    }



}
