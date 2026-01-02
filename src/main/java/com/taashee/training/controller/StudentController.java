package com.taashee.training.controller;

import java.util.List;

import org.springframework.security.core.Authentication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taashee.training.entity.Course;
import com.taashee.training.entity.Instructor;
import com.taashee.training.entity.Student;
import com.taashee.training.service.CourseService;
import com.taashee.training.service.StudentService;

@Controller
@RequestMapping("/student")
public class StudentController {
	   
		private final StudentService studentService;
		 private final CourseService courseService;
		 
		 @Autowired
		public StudentController(StudentService studentService, CourseService courseService) {
			this.studentService = studentService;
			this.courseService = courseService;
		}
		 
		 @GetMapping("/all")
		    public String showAdminDashboard(ModelMap modelmap) {
		        List<Course> courses = courseService.getAllCourses(); 
		        List<Student> students = studentService.getAllStudents(); 
		        modelmap.addAttribute("courses", courses);
		        modelmap.addAttribute("students", students);
		        System.out.println("Courses: " + courses);
		        System.out.println("Students: " + students);

		        return "student";
		    }
	
	}

