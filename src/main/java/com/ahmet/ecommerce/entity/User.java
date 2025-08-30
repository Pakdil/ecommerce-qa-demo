package com.ahmet.ecommerce.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "users")  // DB tablosunun adı "users"
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id otomatik artsın
    private Long id;

    private String username;
    private String password;
    private String email;

    // getter ve setter'lar lazım
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

}
