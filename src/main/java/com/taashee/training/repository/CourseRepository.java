package com.taashee.training.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.taashee.training.entity.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course,Integer> {

	@Modifying
	@Transactional
	@Query(value = "INSERT INTO student_course_rel (student_id, course_id) VALUES (?1, ?2)", nativeQuery = true)
	    void mappingStudentCourseRel(int studentId, int courseId);
	
}
