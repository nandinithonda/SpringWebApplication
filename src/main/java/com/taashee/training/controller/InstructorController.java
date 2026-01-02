
package com.taashee.training.controller;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.taashee.training.entity.Course;
import com.taashee.training.entity.Instructor;
import com.taashee.training.entity.Student;
import com.taashee.training.service.CourseService;
import com.taashee.training.service.InstructorService;
import com.taashee.training.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/instructor")
public class InstructorController {

    
    private final InstructorService instructorService;
    private final CourseService courseService;
    private final StudentService studentService;
    
    @Autowired
    public InstructorController(InstructorService instructorService, CourseService courseService,
			StudentService studentService) {
		this.instructorService = instructorService;
		this.courseService = courseService;
		this.studentService = studentService;
	}

    @GetMapping("/dashboard")
    public String showDashboard(ModelMap model) {
        List<Course> courses = courseService.getAllCourses();
        List<Student> students = studentService.getAllStudents();
        model.addAttribute("courses", courses);
        model.addAttribute("students", students);
        return "instructor-dashboard";
    }

    @GetMapping("/add-student")
    public String showAddStudentForm(ModelMap model) {
        model.addAttribute("student", new Student());
        model.addAttribute("courses", courseService.getAllCourses());
        return "add-student";
    }


    @PostMapping("/student")
    public String saveStudent(@ModelAttribute Student student, @RequestParam("courseId") int courseId) {
        Course courses = courseService.getCoursesByIds(courseId);
        HashSet<Course> course=new HashSet<>();
        course.add(courses);
        student.setCourse((course)); 
        System.out.println(student);
        System.out.println(student.getCourse());
        studentService.addStudent(student);
        courseService.mappingStudentCourseRel(student.getId(),courseId);
        return "redirect:/instructor/dashboard";
    }
    
}
