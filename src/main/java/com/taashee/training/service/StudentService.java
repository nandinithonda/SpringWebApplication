package com.taashee.training.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.taashee.training.entity.Instructor;
import com.taashee.training.entity.Student;
import com.taashee.training.repository.CourseRepository;
import com.taashee.training.repository.InstructorRepository;
import com.taashee.training.repository.StudentRepository;

@Service
public class StudentService {

	private  final StudentRepository studentRepo;
	@Autowired
	public StudentService(StudentRepository studentRepo) {
		this.studentRepo = studentRepo;
	}

	public List<Student> getAllStudents() {
		return studentRepo.findAll();
	}

	public Student addStudent(Student student) {
	 return studentRepo.save(student);
	}
	
}
