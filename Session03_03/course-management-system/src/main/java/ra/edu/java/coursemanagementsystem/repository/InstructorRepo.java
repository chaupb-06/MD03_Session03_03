package ra.edu.java.coursemanagementsystem.repository;

import ra.edu.java.coursemanagementsystem.model.entity.Instructor;

import java.util.List;

public interface InstructorRepo {
    List<Instructor> findAll();
    Instructor findById(int id);
    Instructor create(Instructor instructor);
    Instructor update(int id, Instructor instructor);
    Instructor deleteById(int id);
}
