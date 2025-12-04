package org.example.springbootsession.service;
import org.example.springbootsession.entity.Course;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public interface CourseService {
   void  saveCourse(Course course);
   List<Course> findAllCourse();
   Course findCourseById(Long id);
   void updateCourse(Course course, Long id);
   void deleteCourseById(Long id);
}
