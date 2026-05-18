package ra.edu.java.coursemanagementsystem.repository.impl;

import org.springframework.stereotype.Repository;
import ra.edu.java.coursemanagementsystem.model.entity.Course;
import ra.edu.java.coursemanagementsystem.repository.CourseRepo;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepoImpl implements CourseRepo {
    List<Course> courses = new ArrayList<>();
    public CourseRepoImpl() {
        courses.add(new Course(101, "Java BootCamp", "Active", 1));
        courses.add(new Course(102, "Web Development", "Pending", 1));
        courses.add(new Course(103, "Database Design", "Active", 2));
    }

    @Override
    public List<Course> findAll() {
        return courses;
    }

    @Override
    public Course findById(int id) {
        return courses.stream()
                .filter(course -> course.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Course create(Course course) {
        Course existingCourse = findById(course.getId());
        if (existingCourse == null) {
            courses.add(course);
            return course;
        }
        return null;
    }

    @Override
    public Course update(int id, Course course) {
        Course existingCourse = findById(id);
        if (existingCourse != null) {
            existingCourse.setTitle(course.getTitle());
            existingCourse.setStatus(course.getStatus());
            existingCourse.setInstructorId(course.getInstructorId());
            return existingCourse;
        }
        return null;
    }

    @Override
    public Course deleteById(int id) {
        Course existingCourse = findById(id);
        if (existingCourse != null) {
            courses.remove(existingCourse);
            return existingCourse;
        }
        return null;
    }
}
