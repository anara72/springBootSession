package org.example.springbootsession.controller.controller;


import org.example.springbootsession.entity.Lesson;
import org.example.springbootsession.service.CourseService;
import org.example.springbootsession.service.LessonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/lessons")
public class LessonController {

    private final LessonService lessonService;
    private final CourseService courseService;

    @Autowired
    public LessonController(LessonService lessonService, CourseService courseService) {
        this.lessonService = lessonService;
        this.courseService = courseService;
    }

    @GetMapping
    public String findAllLessons(Model model) {
        model.addAttribute("findAlllessons", lessonService.findAllLessons());
        model.addAttribute("allcourses", courseService.findAllCourse());
        return "AllLessons";
    }

    //create
    @GetMapping("/new")
    public String createLesson(Model model) {
        model.addAttribute("newLesson", new Lesson());
        return "newLesson";
    }

    @PostMapping("/save")
    public String saveLesson(@ModelAttribute Lesson lesson) {
        lessonService.saveLesson(lesson);
        return "redirect:/lessons";
    }

    //update
    @GetMapping("/{id}")
    public String findLessonById(@PathVariable("id") Long id, Model model) {
        model.addAttribute("lesson", lessonService.findLessonById(id));
        return "updateLesson";
    }

    @PostMapping("/update/{id}")
    public String updateLesson(@PathVariable("id") Long id,
                               @ModelAttribute Lesson lesson) {
        lessonService.updateLesson(lesson, id);
        return "redirect:/AllLessons";

    }

    @GetMapping("/delete/{id}")
    public String deleteLesson(@PathVariable("id") Long id, Model model) {
        lessonService.deleteLessonById(id);
        return "redirect:/lessons";

    }
    @PostMapping("/assign/{lessonId}")
    public String assignLessonToCourse(@PathVariable("lessonId") Long lessonId,
                                       @RequestParam("courseId") Long courseId) {
        lessonService.assignLessonToCourse(lessonId, courseId);
        return "redirect:/AllLessons";
    }
    @GetMapping("/without-course/{courseId}")
    public String getLessonsWithoutCourse(@PathVariable Long courseId, Model model) {
        model.addAttribute("lessons", lessonService.getAllLessonsWithoutByCourse(courseId));
        model.addAttribute("courseId", courseId);
        return "lessons_without_course";
    }
}

