package org.example.springbootsession.controller.controller;


import org.example.springbootsession.entity.Student;
import org.example.springbootsession.service.CourseService;
import org.example.springbootsession.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final CourseService courseService;
    @Autowired
    public StudentController( StudentService studentService ,CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping
    public String findAllStudent(Model model) {
        model.addAttribute("AllStudents",studentService.findAllStudent());
        return "AllStudents";
}
     @GetMapping("/new")
    public String createStudent(Model model) {
        model.addAttribute("newStudent", new Student());
        return "newStudent";
     }
     @PostMapping("/save")
    public String saveStudent(Student student) {
        studentService.saveStudent(student);
        return "redirect:/students";
     }
     @GetMapping("/{id}")
    public String getStudents(@PathVariable("id") Long id, Model model) {
        model.addAttribute("updateStudent",studentService.findStudentById(id));
        return "updateStudent";
    }
    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable("id")Long id,
                                @ModelAttribute Student student){
        studentService.updateStudent(student, id);
        return "redirect:/students";
    }
     @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable("id")Long id) {
        studentService.deleteStudentById(id);
        return "redirect:/students";


    }

    @GetMapping("/students/{id}/courses")
    public String studentCourses(@PathVariable Long id, Model model) {
        model.addAttribute("courses", studentService.getStudentCourses(id));
        return "students_courses";
    }




}
