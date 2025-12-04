package org.example.springbootsession.service.Impl;

import lombok.RequiredArgsConstructor;
import org.example.springbootsession.entity.Course;
import org.example.springbootsession.entity.Instructor;
import org.example.springbootsession.repo.CourseRepo;
import org.example.springbootsession.repo.InstructorRepo;
import org.example.springbootsession.service.InstructorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class InstructorServiceImpl implements InstructorService {

    private final InstructorRepo instructorRepo;
    private final CourseRepo courseRepo;

    @Override
    public void saveInstructor(Instructor instructor) {
        instructorRepo.save(instructor);

    }

    @Override
    public List<Instructor> findAllInstructors() {
        return (List<Instructor>) instructorRepo.findAll();
    }

    @Override
    public Instructor findInstructorById(Long id) {
        return instructorRepo.findById(id).orElseThrow(
                () -> new NoSuchElementException(
                        ("Student with id:" + id + "is not exits")));
    }

    @Override
    public void updateInstructor(Instructor instructor, Long id) {
        Instructor instructor1 = instructorRepo.findById(id).orElseThrow(
                () -> new NoSuchElementException("Instructor with id:" + id + "is not exits"));
        instructor1.setFirstName(instructor.getFirstName());
        instructor1.setLastName(instructor.getLastName());
        instructor1.setEmail(instructor.getEmail());
        instructor1.setPhoneNumber(String.valueOf(instructor.getPhoneNumber()));
        instructorRepo.save(instructor1);
    }

    @Override
    public void deleteInstructor(Long id) {
        instructorRepo.deleteById(id);

    }

    @Override
    public void assignInstructorToCourse( Long instructorId,Long courseId) {
        Course course = courseRepo.findById(courseId).orElseThrow(
                () -> new NoSuchElementException("Course with id:" + courseId + "is not exits"));
        Instructor instructor = instructorRepo.findById(instructorId).orElseThrow(
                () -> new NoSuchElementException("Instructor with id:" + instructorId + "is not exits"));
        course.getInstructors().add(instructor);
        instructor.getCourses().add(course);
    }


    @Override
    public List<Instructor> getAllInstructorsWithoutCourse() {
        return instructorRepo.findAllInstructorsByCoursesIsNull();
    }
}


