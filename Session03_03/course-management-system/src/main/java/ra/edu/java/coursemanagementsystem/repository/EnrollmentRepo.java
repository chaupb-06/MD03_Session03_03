package ra.edu.java.coursemanagementsystem.repository;

import ra.edu.java.coursemanagementsystem.model.entity.Enrollment;

import java.util.List;

public interface EnrollmentRepo {
    List<Enrollment> findAll();
    Enrollment findById(int id);
    Enrollment create(Enrollment enrollment);
    Enrollment update(int id, Enrollment enrollment);
    Enrollment deleteById(int id);
}
