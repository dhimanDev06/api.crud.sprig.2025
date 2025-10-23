package org.api.crud.example.api.crud.sprig._5.controller;
import com.fasterxml.jackson.databind.util.JSONPObject;
import org.api.crud.example.api.crud.sprig._5.entity.Address;
import org.api.crud.example.api.crud.sprig._5.entity.User;
import org.api.crud.example.api.crud.sprig._5.exception.ResourceNotFoundException;
import org.api.crud.example.api.crud.sprig._5.repository.AddressRepository;
import org.api.crud.example.api.crud.sprig._5.repository.UserRepository;
import org.api.crud.example.api.crud.sprig._5.service.AddressService;
import org.api.crud.example.api.crud.sprig._5.service.UserService;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService usvc;
    private final AddressService adsvc;
    private UserRepository uRepo;
    private AddressRepository addRepo;

    public UserController(UserService userService, UserRepository uRepo, AddressRepository addRepo, AddressService addressService) {
        this.usvc = userService;
        this.uRepo = uRepo;
        this.addRepo = addRepo;
        this.adsvc = addressService;
    }


    @GetMapping
    public List<User> getAllUsers() { return usvc.getAllUsers(); }


    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) { return usvc.getUserById(id); }

    @PostMapping
    public User createUser(@RequestBody User user) { return usvc.createUser(user); }


    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) { return usvc.updateUser(id, user); }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) { usvc.deleteUser(id); }

    @PostMapping("/{uid}/addressAdd")
    public User addAddress(@PathVariable Long uid, @RequestBody Address address){
        User user = this.uRepo.findById(uid)//.orElseThrow(()-> new Exception("Not found"));
                .orElseThrow(() -> new ResourceNotFoundException("Not found "+uid));
        address.setUser(user);
        this.addRepo.save(address);
//        return this.addRepo.save(address);
        return user;
    }

    @PostMapping("/addressAdd")
    public User addAddressPost(@RequestBody Map<String, Object> res) {
        Object userIdObj = res.get("userId");

        Long uid = Long.parseLong(userIdObj.toString());
        User user = this.uRepo.findById(uid).orElseThrow(() -> new ResourceNotFoundException("Not found "+uid));

        Address address = new Address();
        address.setCity(res.get("city").toString());
        address.setStreet(res.get("street").toString());
        address.setState(res.get("state").toString());
        address.setPostalCode(res.get("postalCode").toString());
        address.setUser(user);
        this.addRepo.save(address);
        return user;

    }

    @PutMapping("/{uid}/upaddress")
    public User updateAddress(@PathVariable Long uid, @RequestBody Address address){
        User user = this.uRepo.findById(uid)//.orElseThrow(()-> new Exception("Not found"));
                .orElseThrow(() -> new ResourceNotFoundException("Not found "+uid));

        Address uadd =   this.addRepo.findById(address.getId()).orElseThrow(() -> new ResourceNotFoundException("Not found "+uid));
        this.adsvc.updateUser(uadd.getId(),address);
        return user;
    }

    @DeleteMapping("/{uid}/address/{id}")
    public void deleteAddress(@PathVariable Long id) { adsvc.deleteAddress(id); }
}
