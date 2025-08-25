package com.example.student.Student.Management.Controller;

import com.example.student.Student.Management.DTO.CourseDTO;
import com.example.student.Student.Management.DTO.StudentDTO;
import com.example.student.Student.Management.Entity.StudentEntity;
import com.example.student.Student.Management.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/addStudent")
    public ResponseEntity addStudent(@RequestBody StudentDTO student){

        ResponseEntity response = studentService.addStudent(student);
        return response;
    }

    @GetMapping("/getStudent")
    public ResponseEntity<List<StudentDTO>> getStudent(){

        List<StudentDTO> studentDTO = studentService.getStudent();
        return ResponseEntity.status(HttpStatus.OK).body(studentDTO);

    }

    @PutMapping("/updateStudent/{id}")
    public ResponseEntity updateStudent(@RequestBody StudentDTO student,@PathVariable int id){

        ResponseEntity studentDTO = studentService.updateStudent(student,id);
        return studentDTO;

    }

    @DeleteMapping("/deleteStudent/{id}")
    public ResponseEntity deleteStudent(@PathVariable int id){

        ResponseEntity studentData = studentService.deleteStudent(id);
        return studentData;

    }

    @PostMapping("/studentID/{studentid}/getCourses/{courseid}")
    public void addCourseToStudent( @PathVariable int studentid, @PathVariable int courseid){

        studentService.addCourseInStudent(studentid, courseid);
        return;

    }

    @GetMapping("/getStudent/{studentid}")
    public StudentDTO getCourseToStudent( @PathVariable int studentid){

        StudentDTO student =  studentService.getCourseInStudent(studentid);
        return student;

    }





}
