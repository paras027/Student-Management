package com.example.student.Student.Management.Controller;

import com.example.student.Student.Management.DTO.CourseDTO;
import com.example.student.Student.Management.DTO.StudentDTO;
import com.example.student.Student.Management.Entity.StudentEntity;
import com.example.student.Student.Management.Repository.StudentRepository;
import com.example.student.Student.Management.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping("/addCourse")
    public ResponseEntity addCourse(@RequestBody CourseDTO course){

        courseService.addCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED).body("Created");
    }

    @GetMapping("/getCourse")
    public ResponseEntity<List<CourseDTO>> getCourse(){

        List<CourseDTO> course = courseService.getCourse();
        return ResponseEntity.status(HttpStatus.OK).body(course);

    }

    @PutMapping("/updateCourse/{id}")
    public ResponseEntity updateCourse(@RequestBody CourseDTO course,@PathVariable int id){

        ResponseEntity CourseDTO = courseService.updateCourse(course,id);
        return CourseDTO;

    }

    @DeleteMapping("/deleteCourse/{id}")
    public ResponseEntity deleteCourse(@PathVariable int id){

        ResponseEntity studentDTO = courseService.deleteCourse(id);
        return studentDTO;
    }


}
