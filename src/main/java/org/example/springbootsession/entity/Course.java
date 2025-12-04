package org.example.springbootsession.entity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;



@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor

public class Course {
    @Id
    @GeneratedValue(
            generator = "course_gen",
            strategy = GenerationType.SEQUENCE
    )
    @SequenceGenerator(
            name = "course_gen",
            sequenceName = "course_seq",
            allocationSize = 1

    )
    private Long id;
    private String title;
    private LocalDate dateOfStart;
    private String description;
    @ManyToMany
    private List<Instructor> instructors;
    @ManyToMany
    private List<Student> students;
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<Lesson> lessons = new ArrayList<>();


    public Course(String title, LocalDate dateOfStart, String description) {
        this.title = title;
        this.dateOfStart = dateOfStart;
        this.description = description;
    }


}
