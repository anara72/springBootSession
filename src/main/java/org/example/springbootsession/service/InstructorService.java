package org.example.springbootsession.service;
import org.example.springbootsession.entity.Instructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public interface InstructorService {
    void saveInstructor(Instructor instructor);
    List<Instructor> findAllInstructors();
    Instructor findInstructorById(Long id);
    void updateInstructor(Instructor instructor, Long id);
    void deleteInstructor(Long id);
    void assignInstructorToCourse(Long instructorId,Long courseId);
    List<Instructor>getAllInstructorsWithoutCourse();
}
