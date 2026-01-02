package com.taashee.training.entity;

import java.util.List;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Instructor {
	    @Id
	   @GeneratedValue(strategy=GenerationType.IDENTITY)
	    private int id;
	    private String name;
	    @OneToMany(mappedBy = "instructor")
	    private Set<Course> courses;
		@Override
		public String toString() {
			 return "Instructor [id=" + id + ", name=" + name + ", courseCount=" + (courses != null ? courses.size() : 0) + "]";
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
		public Set<Course> getCourses() {
			return courses;
		}
		public void setCourses(Set<Course> assignedCourses) {
			this.courses =  assignedCourses;
		}
		
	}
