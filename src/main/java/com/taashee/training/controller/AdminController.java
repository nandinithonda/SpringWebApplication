package com.taashee.training.controller;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.taashee.training.entity.Course;
import com.taashee.training.entity.Instructor;
import com.taashee.training.entity.Student;
import com.taashee.training.service.CourseService;
import com.taashee.training.service.InstructorService;
import com.taashee.training.service.StudentService;

@Controller
@RequestMapping("/admin")
public class AdminController {

 
    private final CourseService courseService;

    private final InstructorService instructorService;
 
    private final StudentService studentService;

    @Autowired
    public AdminController(CourseService courseService, InstructorService instructorService,
			StudentService studentService) {

		this.courseService = courseService;
		this.instructorService = instructorService;
		this.studentService = studentService;
	}


	@GetMapping("/add-course")
    public String showAddCourseForm(ModelMap model) {
        model.addAttribute("course", new Course());
        model.addAttribute("instructors", instructorService.getAllInstructors());
        return "add-course"; 
    }
    
   
    @PostMapping("/course")
    public String saveCourse(@ModelAttribute Course course,ModelMap model) {
        courseService.addCourse(course);
        return showAdminDashboard(model);
    }

    @GetMapping("/all")
    public String showAdminDashboard(ModelMap model) {
        model.put("courses", courseService.getAllCourses());
        model.put("instructors", instructorService.getAllInstructors());
        model.put("students", studentService.getAllStudents());
        return "admin-dashboard";
    }
    
        @GetMapping("/add-instructor")
        public String showAddInstructorForm(ModelMap model) {
            model.addAttribute("instructor", new Instructor());
            model.addAttribute("courses", courseService.getAllCourses());  
            return "add-instructor";
        }

        @PostMapping("/instructor")
        public String saveInstructor(@ModelAttribute Instructor instructor, 
                                     @RequestParam List<Integer> courseIds,
                                     ModelMap model) {
        	Set<Course> assignedCourses = new HashSet<>(courseService.getCoursesByIds(courseIds));
            
            for (Course course : assignedCourses) {
                course.setInstructor(instructor);  
            }
            instructor.setCourses(assignedCourses);
            instructorService.addInstructor(instructor);
            return "redirect:/admin/all";
        }
        
}
