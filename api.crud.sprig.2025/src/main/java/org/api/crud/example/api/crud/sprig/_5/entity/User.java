package org.api.crud.example.api.crud.sprig._5.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    private String name;
    private String email;
//    private String city;
    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Address> addresses;



    public Long getId() { return Id; }
    public void setId(Long id) { this.Id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

//    public String getCity() { return city; }
//    public void setCity(String city) { this.city = city; }

    public List<Address> getAddresses(){ return addresses;}

    public void setAddresses(List<Address> addresses) {
        this.addresses = addresses;
        if (addresses!=null){
            addresses.forEach(a -> a.setUser(this));
        }
    }
}
