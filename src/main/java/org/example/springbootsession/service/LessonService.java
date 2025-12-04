package org.example.springbootsession.service;
import org.example.springbootsession.entity.Instructor;
import org.example.springbootsession.entity.Lesson;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public interface LessonService {
    void saveLesson(Lesson lesson);
    List<Lesson> findAllLessons();
    Lesson findLessonById(Long id);
    void updateLesson(Lesson lesson, Long id);
    void deleteLessonById(Long id);
    void assignLessonToCourse(Long courseId, Long lessonId);
    List<Lesson> getAllLessonsWithoutByCourse(Long courseId);

    //assign Lesson By course-Id
}
