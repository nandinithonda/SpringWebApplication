package com.taashee.training.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.taashee.training.entity.Course;
import com.taashee.training.entity.Instructor;
import com.taashee.training.entity.Student;
import com.taashee.training.repository.CourseRepository;
import com.taashee.training.repository.InstructorRepository;
import com.taashee.training.repository.StudentRepository;

@Service
public class InstructorService {
    
private final InstructorRepository instructorRepository;
private final StudentRepository studentRepo;	
private final CourseRepository courseRepo;
	
	public InstructorService(InstructorRepository instructorRepository, StudentRepository studentRepo,
		CourseRepository courseRepo) {
	super();
	this.instructorRepository = instructorRepository;
	this.studentRepo = studentRepo;
	this.courseRepo = courseRepo;
}
	public List<Instructor> getAllInstructors() {
		return  instructorRepository.findAll();
	}
	public Instructor addInstructor(Instructor instructor) {
		return instructorRepository.save(instructor);
		
	}
	
}
