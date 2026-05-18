package ra.edu.java.coursemanagementsystem.repository.impl;

import org.springframework.stereotype.Repository;
import ra.edu.java.coursemanagementsystem.model.entity.Instructor;
import ra.edu.java.coursemanagementsystem.repository.InstructorRepo;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepoImpl implements InstructorRepo {
    List<Instructor> instructors = new ArrayList<>();
    public InstructorRepoImpl() {
        instructors.add(new Instructor(1, "Nguyen Van A", "a.nguyen@email.com"));
        instructors.add(new Instructor(2, "Tran Thi B", "b.tran@email.com"));
    }

    @Override
    public List<Instructor> findAll() {
        return instructors;
    }

    @Override
    public Instructor findById(int id) {
        return instructors.stream()
                .filter(instructor -> instructor.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Instructor create(Instructor instructor) {
        Instructor existingInstructor = findById(instructor.getId());
        if (existingInstructor == null) {
            instructors.add(instructor);
            return instructor;
        }
        return null;
    }

    @Override
    public Instructor update(int id, Instructor instructor) {
        Instructor existingInstructor = findById(id);
        if (existingInstructor != null) {
            existingInstructor.setName(instructor.getName());
            existingInstructor.setEmail(instructor.getEmail());
            return existingInstructor;
        }
        return null;
    }

    @Override
    public Instructor deleteById(int id) {
        Instructor existingInstructor = findById(id);
        if (existingInstructor != null) {
            instructors.remove(existingInstructor);
            return existingInstructor;
        }
        return null;
    }
}
