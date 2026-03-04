package com.akash.entity;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

    @Value("${student.id}")
    private int id;

    @Value("${student.name}")
    private String name;

    @Value("${student.year}")
    private int year;

    @Value("${student.email}")
    private String email;

    @Value("${student.phone}")
    private String phone;

    public void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Year: " + year);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }
}