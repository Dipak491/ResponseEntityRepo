package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.entity.Student;
import com.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
	private StudentRepository repo;
	
	@Override
	public Student saveStudent(Student student) {
		return repo.save(student);
	}

	@Override
	public List<Student> getAllStudent() {
		return repo.findAll();
	}

	@Override
	public Student getById(Long id) {
		return repo.findById(id).
				orElseThrow();
		
	}

	@Override
	public Student updateStudent(Long id, Student student) {
		Student existing = getById(id);
		
		existing.setName(student.getName());
		existing.setSurname(student.getSurname());
		
		return repo.save(existing);
	}

	@Override
	public void deleteStudent(Long id) {
		Student existing =  getById(id);
		repo.delete(existing);
		
		
	}

	
}
