package com.lms.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("Faculty")
public class Faculty extends User {

    public Faculty() {}

    public Faculty(int id, String name, String password) {
        super(id, name, password);
    }
}
