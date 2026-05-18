package ra.edu.java.coursemanagementsystem.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.java.coursemanagementsystem.model.entity.Instructor;
import ra.edu.java.coursemanagementsystem.repository.InstructorRepo;
import ra.edu.java.coursemanagementsystem.service.InstructorService;

import java.util.List;

@Service
public class InstructorServiceImpl implements InstructorService {
    private InstructorRepo instructorRepo;
    @Autowired
    public InstructorServiceImpl(InstructorRepo instructorRepo) {
        this.instructorRepo = instructorRepo;
    }

    @Override
    public List<Instructor> getAllInstructors() {
        return instructorRepo.findAll();
    }

    @Override
    public Instructor getInstructorById(int id) {
        return instructorRepo.findById(id);
    }

    @Override
    public Instructor createInstructor(Instructor instructor) {
        return instructorRepo.create(instructor);
    }

    @Override
    public Instructor updateInstructor(int id, Instructor instructor) {
        return instructorRepo.update(id, instructor);
    }

    @Override
    public Instructor deleteInstructorById(int id) {
        return instructorRepo.deleteById(id);
    }
}
