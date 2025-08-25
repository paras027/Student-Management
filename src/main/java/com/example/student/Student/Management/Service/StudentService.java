package com.example.student.Student.Management.Service;

import com.example.student.Student.Management.DTO.CourseDTO;
import com.example.student.Student.Management.DTO.StudentDTO;
import com.example.student.Student.Management.Entity.CoursesEntity;
import com.example.student.Student.Management.Entity.StudentEntity;
import com.example.student.Student.Management.Repository.CourseRepository;
import com.example.student.Student.Management.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    public ResponseEntity addStudent(@RequestBody StudentDTO student){

        StudentEntity studentEntity = new StudentEntity();
        studentEntity.setFirstName((student.getFirstName()));
        studentEntity.setLastName((student.getLastName()));
        studentEntity.setAge((student.getAge()));

        studentRepository.save(studentEntity);
        return ResponseEntity.ok().body("Created Successfully");

    }
    public List<StudentDTO> getStudent(){

        List<StudentEntity> studentEntity = studentRepository.findAll();

        List<StudentDTO> studentData = new ArrayList<>();
        for (StudentEntity studentEntity1 : studentEntity) {
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setFirstName(studentEntity1.getFirstName());
            studentDTO.setLastName(studentEntity1.getLastName());
            studentDTO.setAge(studentEntity1.getAge());
            studentData.add(studentDTO);
        }
        return studentData;

    }
    public ResponseEntity updateStudent(StudentDTO student,int id){

        Optional<StudentEntity> studentdentity = studentRepository.findById(id);

        if(studentdentity.isPresent()){
            StudentEntity studentEntity = studentdentity.get();
            studentEntity.setFirstName(student.getFirstName());
            studentEntity.setLastName(student.getLastName());
            studentEntity.setAge(student.getAge());
            studentRepository.save(studentEntity);
            return ResponseEntity.ok().body("Updated Successfully");
        }
        return ResponseEntity.ok().body("Failed to update Successfully");
    }

    public ResponseEntity deleteStudent(int id){

        studentRepository.deleteById(id);
        return ResponseEntity.ok().body("Deleted Successfully");

    }

    public void addCourseInStudent(int studentid, int courseid){

        StudentEntity studentEntity = studentRepository.findById(studentid).get();

        CoursesEntity courseEntity = courseRepository.findById(courseid).get();

        studentEntity.getCourses().add(courseEntity);
        studentRepository.save(studentEntity);
    }

    public StudentDTO getCourseInStudent(int studentid){

        StudentEntity studentEntity = studentRepository.findById(studentid).get();
        List<CoursesEntity> courseEntity = studentEntity.getCourses();
        StudentDTO student = new StudentDTO();
        student.setFirstName(studentEntity.getFirstName());
        student.setLastName(studentEntity.getLastName());
        student.setAge(studentEntity.getAge());
        List<CourseDTO> courseDTOs = studentEntity.getCourses().stream()
                .map(course -> {
                    CourseDTO c = new CourseDTO();
                    c.setCourseName(course.getCourseName());
                    c.setDescription(course.getDescription());
                    return c;
                }).toList();

        student.setCourses(courseDTOs);
        return student;
    }
}
