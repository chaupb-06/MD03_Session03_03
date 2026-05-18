package ra.edu.java.coursemanagementsystem.repository.impl;

import org.springframework.stereotype.Repository;
import ra.edu.java.coursemanagementsystem.model.entity.Enrollment;
import ra.edu.java.coursemanagementsystem.repository.EnrollmentRepo;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepoImpl implements EnrollmentRepo {
    List<Enrollment> enrollments = new ArrayList<>();
    public EnrollmentRepoImpl() {
        enrollments.add(new Enrollment(1001, "Nguyen Duc Hong Quan", 101));
        enrollments.add(new Enrollment(1002, "Le Van C", 103));
    }

    @Override
    public List<Enrollment> findAll() {
        return enrollments;
    }

    @Override
    public Enrollment findById(int id) {
        return enrollments.stream()
                .filter(enrollment -> enrollment.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Enrollment create(Enrollment enrollment) {
        Enrollment existingEnrollment = findById(enrollment.getId());
        if (existingEnrollment == null) {
            enrollments.add(enrollment);
            return enrollment;
        }
        return null;
    }

    @Override
    public Enrollment update(int id, Enrollment enrollment) {
        Enrollment existingEnrollment = findById(id);
        if (existingEnrollment != null) {
            existingEnrollment.setStudentName(enrollment.getStudentName());
            existingEnrollment.setCourseId(enrollment.getCourseId());
            return existingEnrollment;
        }
        return null;
    }

    @Override
    public Enrollment deleteById(int id) {
        Enrollment existingEnrollment = findById(id);
        if (existingEnrollment != null) {
            enrollments.remove(existingEnrollment);
            return existingEnrollment;
        }
        return null;
    }
}
