package com.example.project1.controller;


import com.example.project1.dto.Response;
import com.example.project1.entity.Course;
import com.example.project1.service.CourseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    public CourseController(CourseService courseservice) {
        this.courseservice = courseservice;
    }

    private final CourseService courseservice;


    @GetMapping("/{id}")
    public Course Getcourse(@PathVariable Long id){
        return courseservice.getCourseById(id);
    }

    @PostMapping
    public Response AddCourse(@RequestBody Course course){
        return courseservice.addCourse(course);
    }

    @PutMapping("/{id}")
    public Response Updatecourse(@PathVariable Long id,
                               @RequestBody Course course){
        return courseservice.updateCourse(id,course);

    }

    @DeleteMapping("/{id}")
    public Response DeleteCourse(@PathVariable Long id){
        return courseservice.deletecourse(id);
    }
}
