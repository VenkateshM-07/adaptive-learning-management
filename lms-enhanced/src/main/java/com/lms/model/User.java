package com.lms.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "role", discriminatorType = DiscriminatorType.STRING)
public abstract class User {

    @Id
    @Column(name = "user_id")
    private int userId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String password;

    @Column(name = "role", insertable = false, updatable = false)
    private String role;

    public User() {}

    public User(int userId, String name, String password) {
        this.userId   = userId;
        this.name     = name;
        this.password = password;
    }

    public int    getUserId()   { return userId; }
    public String getUserName() { return name; }
    public String getPassword() { return password; }
    public String getRole()     { return role; }

    public void setUserId(int userId)     { this.userId = userId; }
    public void setName(String name)      { this.name = name; }
    public void setPassword(String pass)  { this.password = pass; }

    public void displayRole() {
        System.out.println("Role: " + role);
    }
}
