package org.example.springbootsession.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Calendar;

@Entity
@Table(name = "lessons")
@Getter
@Setter
@NoArgsConstructor

public class Lesson {
    @Id
    @GeneratedValue(
            generator = "lesson_gen",
            strategy = GenerationType.SEQUENCE
    )
    @SequenceGenerator(
            name = "lesson_gen",
            sequenceName = "lesson_seq",
            allocationSize = 1

    )
    private Long id;
    private String title;
    private LocalDate publishDate;
    private String description;
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    public Lesson(String title, LocalDate publishDate, String description) {
        this.title = title;
        this.publishDate = publishDate;
        this.description = description;
    }


}