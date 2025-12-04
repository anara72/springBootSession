package org.example.springbootsession.repo;

import org.example.springbootsession.entity.Course;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepo extends CrudRepository<Course,Long> {
}
