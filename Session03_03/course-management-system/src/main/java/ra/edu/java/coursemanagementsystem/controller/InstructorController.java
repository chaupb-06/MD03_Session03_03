package ra.edu.java.coursemanagementsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.java.coursemanagementsystem.model.dto.response.ApiResponse;
import ra.edu.java.coursemanagementsystem.model.entity.Instructor;
import ra.edu.java.coursemanagementsystem.service.InstructorService;

import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {
    private final InstructorService instructorService;
    @Autowired
    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }
    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructors(){
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Get all instructors successfully!",
                instructorService.getAllInstructors()
        ), HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(@PathVariable int id){
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Get instructor " + id + " successfully!",
                instructorService.getInstructorById(id)
        ), HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(@RequestBody Instructor instructor){
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Create instructor successfully!",
                instructorService.createInstructor(instructor)
        ), HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> updateInstructor(@PathVariable int id, @RequestBody Instructor instructor){
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Update instructor " + id + " successfully!",
                instructorService.updateInstructor(id, instructor)
        ), HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> deleteInstructor(@PathVariable int id){
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Delete instructor " + id + " successfully!",
                instructorService.deleteInstructorById(id)
        ), HttpStatus.NO_CONTENT);
    }
}
