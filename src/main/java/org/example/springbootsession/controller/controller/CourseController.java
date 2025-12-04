package org.example.springbootsession.controller.controller;
import org.example.springbootsession.entity.Course;
import org.example.springbootsession.service.CourseService;
import org.example.springbootsession.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

    @Controller
    @RequestMapping("/courses")
    public class CourseController {


        private final CourseService courseService;
        private final InstructorService instructorService;

        @Autowired
        public CourseController(CourseService courseService, InstructorService instructorService) {
            this.courseService = courseService;
            this.instructorService = instructorService;
        }

        @GetMapping()
        public String findAllCourses(Model model) {
            model.addAttribute("findAll", courseService.findAllCourse());
//            model.addAttribute("instructors", instructorService.getAllInstructorsWithoutCourse());
            return "getAllCourses";
        }

        @GetMapping("/new")
        public String createCourse(Model model) {
            model.addAttribute("newCourse", new Course());
            return "newCourse";
        }

        @PostMapping("/save")
        public String saveCourse(@ModelAttribute("newCourse") Course course) {
            courseService.saveCourse(course);
            return "redirect:/courses";
        }

        //update
        @GetMapping("/{id}")
        public String findById(@PathVariable("id") Long id, Model model) {
            model.addAttribute("course", courseService.findCourseById(id));
            return "updateCourse";
        }

        @PostMapping("/{id}/update")
        public String updateCourse(@PathVariable("id") Long id,
                                   @ModelAttribute Course course) {
            courseService.updateCourse(course, id);
            return "redirect:/courses";
        }
        @GetMapping("/delete/{id}")
        public String deleteCourse(@PathVariable("id") Long id) {
            courseService.deleteCourseById(id);
            return "redirect:/courses";
        }



        }


