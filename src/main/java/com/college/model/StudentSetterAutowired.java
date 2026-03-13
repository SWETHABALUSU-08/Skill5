package com.college.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("studentSetter")
public class StudentSetterAutowired {
    private int id;
    private String name;
    private String gender;
    private Certification certification;

    public StudentSetterAutowired() {
        this.id = 3;
        this.name = "Mike Johnson";
        this.gender = "Male";
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public Certification getCertification() {
        return certification;
    }

    @Autowired
    public void setCertification(Certification certification) {
        this.certification = certification;
    }

    @Override
    public String toString() {
        return "StudentSetterAutowired{id=" + id + ", name='" + name + "', gender='" + gender + 
               ", certification=" + certification + "}";
    }
}
