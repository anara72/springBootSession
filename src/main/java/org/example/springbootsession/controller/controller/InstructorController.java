package org.example.springbootsession.controller.controller;
import org.example.springbootsession.entity.Instructor;
import org.example.springbootsession.service.CourseService;
import org.example.springbootsession.service.InstructorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/instructors")

public class InstructorController {

    private final InstructorService instructorService;
    private final CourseService courseService;

    public InstructorController(InstructorService instructorService, CourseService courseService) {
        this.instructorService = instructorService;
        this.courseService = courseService;
    }

    @GetMapping()
    public String findAllInstructors(Model model) {
        model.addAttribute("findAllInstructors", instructorService.findAllInstructors());
        model.addAttribute("findAll", courseService.findAllCourse());
        model.addAttribute("instructors", instructorService.getAllInstructorsWithoutCourse());
        return "AllInstructors";
    }

    @GetMapping("/new")
    public String createInstructor(Model model) {
        model.addAttribute("newInstructor", new Instructor());
        return "newInstructor";
    }

    @PostMapping("/save")
    public String saveInstructor(@ModelAttribute("newInstructor") Instructor instructor) {
        instructorService.saveInstructor(instructor);
        return "redirect:/instructors";
    }

    //update
    @GetMapping("/update/{id}")
    public String getInstructor(@PathVariable("id") Long id, Model model) {
        model.addAttribute("instructor", instructorService.findInstructorById(id));
        return "updateInstructor";
    }

    @PostMapping("/{id}")
    public String updateInstructor(@PathVariable("id") Long id,
                                   @ModelAttribute Instructor instructor) {
        instructorService.updateInstructor(instructor, id);
        return "redirect:/instructors";
    }

    @GetMapping("/delete/{id}")
    public String deleteInstructor(@PathVariable("id") Long id) {
        instructorService.deleteInstructor(id);
        return "redirect:/instructors";
    }
    @PostMapping("/assign/{instructorId}")
    public String assignInstructorToCourse(@PathVariable Long instructorId,
                                           @RequestParam Long courseId) {
        instructorService.assignInstructorToCourse(instructorId, courseId);
        return "redirect:/instructors";
    }

}