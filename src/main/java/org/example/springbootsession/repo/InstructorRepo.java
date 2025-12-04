package org.example.springbootsession.repo;

import org.example.springbootsession.entity.Instructor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InstructorRepo extends CrudRepository<Instructor,Long> {

    List<Instructor> findAllInstructorsByCoursesIsNull();
}
