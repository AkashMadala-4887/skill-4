package com.akash.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.akash.entity.StudentProperties;

@SpringBootApplication
public class SpringbootStudentApplication implements CommandLineRunner {

    @Autowired
    private StudentProperties student;

    public static void main(String[] args) {
        SpringApplication.run(SpringbootStudentApplication.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("Student ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Year: " + student.getYear());
        System.out.println("Email: " + student.getEmail());
        System.out.println("Phone: " + student.getPhone());
    }
}