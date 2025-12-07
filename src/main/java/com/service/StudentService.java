package com.service;

import java.util.List;

import com.entity.Student;

public interface StudentService {
	

	Student saveStudent(Student student);
	
	List<Student>getAllStudent();
	
	Student getById(Long id);
	
	Student updateStudent(Long id, Student student);

	void deleteStudent(Long id);
	
	
	
	

}
