package com.example.student.Student.Management.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class CoursesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    public String getCourseName() {
        return courseName;
    }

    @ManyToMany(mappedBy = "courses")
    @JsonIgnore
    private List<StudentEntity> students = new ArrayList<>();

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    private String courseName;
    private String description;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public List<StudentEntity> getStudents() {
        return students;
    }

    public void setStudents(List<StudentEntity> students) {
        this.students = students;
    }

}
