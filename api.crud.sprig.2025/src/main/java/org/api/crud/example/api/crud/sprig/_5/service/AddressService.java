package org.api.crud.example.api.crud.sprig._5.service;

import org.api.crud.example.api.crud.sprig._5.entity.Address;
import org.api.crud.example.api.crud.sprig._5.repository.AddressRepository;
import org.springframework.stereotype.Service;

@Service
public class AddressService {
    private final AddressRepository repo;

    public AddressService(AddressRepository repo){
        this.repo = repo;
    }

    public Address updateUser(Long id, Address add) {
        Address existing = repo.findById(id).orElseThrow();
        existing.setStreet(add.getStreet());
        existing.setPostalCode(add.getPostalCode());
        existing.setState(add.getState());
        existing.setCity(add.getCity());
        return repo.save(existing);
    }

    public void deleteAddress(Long id){
        repo.deleteById(id);
    }
}
