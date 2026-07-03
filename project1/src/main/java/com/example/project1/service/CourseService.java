package com.example.project1.service;


import com.example.project1.dto.Response;
import com.example.project1.entity.Course;
import com.example.project1.repository.CourseRepo;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
    public CourseService(CourseRepo courserepo) {
        this.courserepo = courserepo;
    }

    private final CourseRepo courserepo;

    public Response addCourse(Course course){
        courserepo.save(course);
        return new Response("successfully added",200);
    }

    public Course getCourseById(Long id){
        return courserepo.findById(id).orElse(null);
    }

    public Response deletecourse(Long id){
        courserepo.deleteById(id);
        return new Response("successfully deleted",200);
    }

    public Response updateCourse(Long id,Course newCourse){
        Course course=courserepo.findById(id).orElse(null);

        course.setCourseName(newCourse.getCourseName());
        courserepo.saveAndFlush(course);

        return  new Response("successfully added",200);
    }
}
