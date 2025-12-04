package org.example.springbootsession.service.Impl;


import lombok.RequiredArgsConstructor;

import org.example.springbootsession.entity.Course;
import org.example.springbootsession.repo.CourseRepo;
import org.example.springbootsession.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepo courseRepo;
    @Override
    public void saveCourse(Course course) {
        courseRepo.save(course);
    }

    @Override
    public List<Course> findAllCourse() {
        return (List<Course>) courseRepo.findAll();
    }

    @Override
    public Course findCourseById(Long id) {
        return courseRepo.findById(id).orElseThrow(
                ()-> new NoSuchElementException(
                        ("Course with id:" + id + "is not exits")));

    }

    @Override
    public void updateCourse(Course course, Long id) {
        Course course1 = courseRepo.findById(id).get();
        course1.setTitle(course.getTitle());
        course1.setDateOfStart(course.getDateOfStart());
        course1.setDescription(course.getDescription());
        courseRepo.save(course1);

    }

    @Override
    public void deleteCourseById(Long id) {
        courseRepo.deleteById(id);

    }
}
