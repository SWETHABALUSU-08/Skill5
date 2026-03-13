package com.college.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("studentConstructor")
public class StudentConstructorAutowired {
    private int id;
    private String name;
    private String gender;
    private Certification certification;

    @Autowired
    public StudentConstructorAutowired(Certification certification) {
        this.id = 2;
        this.name = "Jane Smith";
        this.gender = "Female";
        this.certification = certification;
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

    @Override
    public String toString() {
        return "StudentConstructorAutowired{id=" + id + ", name='" + name + "', gender='" + gender + 
               ", certification=" + certification + "}";
    }
}
