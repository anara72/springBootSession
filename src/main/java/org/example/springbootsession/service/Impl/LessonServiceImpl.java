package org.example.springbootsession.service.Impl;
import lombok.RequiredArgsConstructor;
import org.example.springbootsession.entity.Course;
import org.example.springbootsession.entity.Lesson;
import org.example.springbootsession.repo.CourseRepo;
import org.example.springbootsession.repo.LessonRepo;
import org.example.springbootsession.service.LessonService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {

        private final LessonRepo lessonRepo;
        private final CourseRepo courseRepo;



        @Override
    public void saveLesson(Lesson lesson) {
            lessonRepo.save(lesson);

        }
        @Override
        public List<Lesson> findAllLessons() {
            return (List<Lesson>) lessonRepo.findAll();
        }

    @Override
    public Lesson findLessonById(Long id) {
        return lessonRepo.findById(id).
                orElseThrow(() -> new NoSuchElementException(
                        ("Lesson with id:"+id+"is not exits")));


    }

    @Override
    public void updateLesson(Lesson lesson, Long id) {
        Lesson lesson1 = lessonRepo.findById(id).orElseThrow(
                () -> new NoSuchElementException("Lesson with id:"+id+"is not exits"));
        lesson1.setTitle(lesson.getTitle());
        lesson1.setPublishDate(lesson.getPublishDate());
        lesson1.setDescription(lesson.getDescription());
        lessonRepo.save(lesson1);

    }

    @Override
    public void deleteLessonById(Long id) {
            lessonRepo.deleteById(id);

    }

    @Override
    public void assignLessonToCourse(Long lessonId,Long courseId) {
        Course course = courseRepo.findById(courseId).orElseThrow(
                () -> new NoSuchElementException(("Course with id:"+courseId+"is not exits")));
        Lesson lesson = lessonRepo.findById(lessonId).orElseThrow(
                () -> new NoSuchElementException(("Lesson with id:"+lessonId+"is not exits")));
        course.getLessons().add(lesson);
        lessonRepo.save(lesson);
    }

    @Override
    public List<Lesson> getAllLessonsWithoutByCourse(Long courseId) {
        return lessonRepo.getAllLessonsWithoutByCourse(courseId);
    }

}


