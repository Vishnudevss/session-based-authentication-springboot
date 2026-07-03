package com.example.project1.controller;

import com.example.project1.dto.Response;
import com.example.project1.entity.Student;
import com.example.project1.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    public StudentController(StudentService studentservice) {
        this.studentservice = studentservice;
    }

    private final StudentService studentservice;

    @GetMapping("/{id}")
    public Student Getstudents(@PathVariable Long id){
        return studentservice.getStudentById(id);
    }

    @PostMapping
    public Response Addstudent(@RequestBody Student student){
        return studentservice.addStudent(student);
    }

    @PutMapping("/{id}")
    public Response Updatestudent(@PathVariable Long id,
            @RequestBody Student student){
        return studentservice.updateStudent(id,student);
    }

    @DeleteMapping("/{id}")
    public Response Deleteuser(@PathVariable Long id){
        return studentservice.deleteStudent(id);
    }

    @GetMapping()
    public List<Student> getallstudents(){
        return studentservice.getAllStudents();
    }

}
