package com.example.project1.service;

import com.example.project1.dto.Response;
import com.example.project1.entity.Student;
import com.example.project1.repository.StudentRepo;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class StudentService {

    public StudentService(StudentRepo studentrepo) {
        this.studentrepo = studentrepo;
    }

    private final StudentRepo studentrepo;

    public  List<Student> getAllStudents() {
        return studentrepo.findAll();
    }


    public Response addStudent(Student student){
        studentrepo.save(student);
        return new Response("successfully added",200);
    }

    public Student getStudentById(Long id){
        return studentrepo.findById(id).orElse(null);
    }

    public Response deleteStudent(Long id){
        studentrepo.deleteById(id);
        return new Response("successfully deleted",200);
    }

    public Response updateStudent(Long id,Student newStudent){
       Student student=studentrepo.findById(id).orElse(null);

       student.setName(newStudent.getName());
       student.setEmail(newStudent.getEmail());
       studentrepo.save(student);
       return new Response("successfully updated",200);
    }

}
