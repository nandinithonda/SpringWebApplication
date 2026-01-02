package com.taashee.training.entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;

@Entity
public class Course {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	private String name;
	@ManyToOne
	private Instructor instructor;
	@ManyToMany
	@JoinTable(
	    name = "student_course_rel", 
	    joinColumns = @JoinColumn(name = "course_id"), 
	    inverseJoinColumns = @JoinColumn(name = "student_id")
	)
	private List<Student> students;
	public List<Student> getStudents() {
		return students;
	}

	public void setStudents(List<Student> students) {
		this.students = students;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Instructor getInstructor() {
		return instructor;
	}

	public void setInstructor(Instructor instructor) {
		this.instructor = instructor;
	}

	
	@Override
	public String toString() {
		 return "Course [id=" + id + ", name=" + name + 
	               ", instructor=" + (instructor != null ? instructor.getName() : "No instructor") + 
	               ", studentCount=" + (students != null ? students.size() : 0) + "]";
	}
	
	
}
