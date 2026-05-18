package ra.edu.java.coursemanagementsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.java.coursemanagementsystem.model.dto.response.ApiResponse;
import ra.edu.java.coursemanagementsystem.model.entity.Course;
import ra.edu.java.coursemanagementsystem.service.CourseService;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService courseService;
    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }
    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses(){
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Get all courses successfully!",
                courseService.getAllCourses()
        ), HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable int id){
        return new ResponseEntity<>(new ApiResponse<>(
           true,
           "Get course " + id + " successfully!",
           courseService.getCourseById(id)
        ), HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(@RequestBody Course course){
        return new ResponseEntity<>(new ApiResponse<>(
           true,
           "Insert course successfully!",
           courseService.createCourse(course)
        ), HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(@PathVariable int id, @RequestBody Course course){
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Update course " + id + " successfully!",
                courseService.updateCourse(id, course)
        ), HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> deleteCourse(@PathVariable int id){
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Delete course " + id + " successfully!",
                courseService.deleteCourseById(id)
        ), HttpStatus.NO_CONTENT);
    }
}
