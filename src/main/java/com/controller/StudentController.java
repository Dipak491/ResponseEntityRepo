package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.entity.Student;
import com.service.StudentService;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@RequestMapping("/students")
public class StudentController {

	@Autowired
	private StudentService service;
	
	
	@PostMapping
	public ResponseEntity<Student>saveStudent(@RequestBody Student student)
	{
		Student saved = service.saveStudent(student);
		return new ResponseEntity<>(saved,HttpStatus.CREATED);
	}
	
	
	
	@GetMapping
	public ResponseEntity<List<Student>>getAllStudent()
	{
		return  ResponseEntity.ok(service.getAllStudent());
	}
	
	
	@GetMapping("{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
		return ResponseEntity.ok(service.getById(id));
	}
	
	@PutMapping("{id}")
	public ResponseEntity<Student>updateStudent(@PathVariable Long id, @RequestBody Student student)
	{
		Student updated = service.updateStudent(id, student);
		return ResponseEntity.ok(updated);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteStudene(@PathVariable Long id)
	{
		service.deleteStudent(id);
		return ResponseEntity.ok("Student deleted Sucessfully");
	}
	
	
}
