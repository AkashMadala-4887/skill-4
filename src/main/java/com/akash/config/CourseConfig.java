package com.akash.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.akash.entity.Course;

@Configuration
public class CourseConfig {

    @Bean
    public Course course() {
        // same as <bean id="course" class="..."> in XML
        return new Course("Spring Boot", 6);
    }
}