package com.example.project1.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Courses")
public class Course {

    public Course(Long id, String courseName) {
        this.id = id;
        this.courseName = courseName;
    }

    @Id
    private Long id;

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    private String courseName;

    public Course(){}
}
