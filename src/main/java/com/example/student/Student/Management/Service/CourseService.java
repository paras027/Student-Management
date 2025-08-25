package com.example.student.Student.Management.Service;


import com.example.student.Student.Management.DTO.CourseDTO;
import com.example.student.Student.Management.DTO.StudentDTO;
import com.example.student.Student.Management.Entity.CoursesEntity;
import com.example.student.Student.Management.Entity.StudentEntity;
import com.example.student.Student.Management.Repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public ResponseEntity addCourse(@RequestBody CourseDTO course) {

        CoursesEntity coursesEntity = new CoursesEntity();
        coursesEntity.setCourseName((course.getCourseName()));
        coursesEntity.setDescription((course.getDescription()));

        courseRepository.save(coursesEntity);
        return ResponseEntity.ok().body("Created Successfully");

    }
    public List<CourseDTO> getCourse(){

        List<CoursesEntity> courseEntity = courseRepository.findAll();

        List<CourseDTO> courseData = new ArrayList<>();
        for (CoursesEntity courseEntity1 : courseEntity) {
            CourseDTO courseDTO = new CourseDTO();
            courseDTO.setCourseName(courseEntity1.getCourseName());
            courseDTO.setDescription(courseEntity1.getDescription());
            courseData.add(courseDTO);
        }
        return courseData;
    }

    public ResponseEntity updateCourse(CourseDTO course,int id){

        Optional<CoursesEntity> courseIdentity = courseRepository.findById(id);
        if(courseIdentity.isPresent()){
            CoursesEntity courseEntity = courseIdentity.get();
            courseEntity.setCourseName(course.getCourseName());
            courseEntity.setDescription(course.getDescription());
            courseRepository.save(courseEntity);
            return ResponseEntity.ok().body("Updated Successfully");
        }
        return ResponseEntity.ok().body("Not Updated Successfully");

    }
    public ResponseEntity deleteCourse(int id){

        courseRepository.deleteById(id);
        return ResponseEntity.ok().body("Deleted Successful♦ly");

    }

}
