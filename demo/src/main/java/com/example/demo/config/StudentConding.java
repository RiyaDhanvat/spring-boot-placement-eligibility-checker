package com.example.demo.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.*;

@Component
@ConfigurationProperties(prefix = "placement")
public class StudentConding {

    private List<Student> students = new ArrayList<>();

    public List<Student> getStudents()
    {
        return  students;
    }
    public void setStudents(List<Student> students)
    {
        this.students=students;
    }
}
