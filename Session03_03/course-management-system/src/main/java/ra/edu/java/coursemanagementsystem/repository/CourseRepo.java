package ra.edu.java.coursemanagementsystem.repository;

import ra.edu.java.coursemanagementsystem.model.entity.Course;

import java.util.List;

public interface CourseRepo {
    List<Course> findAll();
    Course findById(int id);
    Course create(Course course);
    Course update(int id, Course course);
    Course deleteById(int id);
}
