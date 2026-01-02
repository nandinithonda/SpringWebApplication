package com.taashee.training.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.taashee.training.entity.Course;
import com.taashee.training.entity.Instructor;
import com.taashee.training.repository.CourseRepository;
import com.taashee.training.repository.InstructorRepository;

import java.util.List;

	@Service
	public class CourseService {

	    private final  CourseRepository courseRepo;

	    private final InstructorRepository instructorRepo;
        
	    @Autowired
	    public CourseService(CourseRepository courseRepo, InstructorRepository instructorRepo) {
			this.courseRepo = courseRepo;
			this.instructorRepo = instructorRepo;
		}

		public List<Course> getAllCourses() {
	        return courseRepo.findAll();
	    }

	    public Course addCourse(Course course) {
	        return courseRepo.save(course);
	    }

	    public Course assignCourseToInstructor(int courseId, int instructorId) throws Throwable
	    {
	    	Course course = courseRepo.findById(courseId).orElseThrow(() -> new RuntimeException("Course not found"));
	        Instructor instructor = (Instructor) instructorRepo.findById(instructorId).orElseThrow(() -> new RuntimeException("Instructor not found"));
            (course).setInstructor(instructor);
	        return courseRepo.save(course);
	    }

		public Course getCoursesByIds(int courseId) {
			 return  courseRepo.findById(courseId).orElseThrow(() -> new RuntimeException("Course not found"));
		}

		public void mappingStudentCourseRel(int id, int courseId) {
			
			courseRepo.mappingStudentCourseRel(id,courseId);
		}

		public List<Course> getCoursesByIds(List<Integer> courseIds) {
			return courseRepo.findAllById(courseIds);
		}
	}
		


