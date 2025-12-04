package org.example.springbootsession.repo;

import org.example.springbootsession.entity.Lesson;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LessonRepo extends CrudRepository<Lesson,Long> {
    List<Lesson> getAllLessonsWithoutByCourse(Long attr0);
}
