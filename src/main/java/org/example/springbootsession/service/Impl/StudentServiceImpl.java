package org.example.springbootsession.service.Impl;
import lombok.RequiredArgsConstructor;
import org.example.springbootsession.entity.Course;
import org.example.springbootsession.entity.Student;
import org.example.springbootsession.repo.CourseRepo;
import org.example.springbootsession.repo.StudentRepo;
import org.example.springbootsession.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;


@Service
    @RequiredArgsConstructor
    public class StudentServiceImpl  implements StudentService {

    private final StudentRepo studentRepo;
    private final CourseRepo courseRepo;

        @Override
        public void saveStudent(Student student) {
            studentRepo.save(student);

        }

        @Override
        public List<Student> findAllStudent() {
            return (List<Student>) studentRepo.findAll();
        }
        @Override
        public Student findStudentById(Long id) {
            return studentRepo.findById(id)
                    .orElseThrow(() -> new NoSuchElementException(
                            ("Student with id:"+id+"is not exits")));

        }

        @Override
        public void updateStudent(Student student, Long id) {
            Student student1 = studentRepo.findById(id).get();
            student1.setFirstName(student.getFirstName());
             student1.setLastName(student.getLastName());
             student1.setEmail(student.getEmail());
             student1.setPhoneNumber(student.getPhoneNumber());
             studentRepo.save(student1);

        }

        @Override
        public void deleteStudentById(Long id) {
            studentRepo.deleteById(id);

        }

        public void addStudentToCourse(Long courseId, Long studentId) {
                Course course = courseRepo.findById(courseId)
                        .orElseThrow(() -> new NoSuchElementException("course with id:" + courseId + "not found"));
                Student student = studentRepo.findById(studentId)
                        .orElseThrow(() -> new NoSuchElementException("Student with id:" + studentId + "not found"));
                course.getStudents().add(student);
                courseRepo.save(course);
            }

        public List<Course> getStudentCourses(Long studentId) {
            Student student = findStudentById(studentId);
            return student.getCourses();
        }
    }



