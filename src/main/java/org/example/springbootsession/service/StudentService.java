package org.example.springbootsession.service;
import org.example.springbootsession.entity.Course;
import org.example.springbootsession.entity.Student;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public interface StudentService {
    void saveStudent(Student student);

    List<Student> findAllStudent();

    Student findStudentById(Long id);

    void updateStudent(Student student, Long id);

    void deleteStudentById(Long id);

    void addStudentToCourse(Long courseId, Long studentId);

    List<Course> getStudentCourses(Long studentId);
}

