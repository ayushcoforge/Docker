package com.coforge.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.entities.Student;
import com.coforge.services.StudentService;
@RestController
public class StudentController {
	@Autowired
	private StudentService service;
	@GetMapping("/student")

	public List<Student> getAllStudent(){
		return service.getAllStudent();
	}
@PostMapping("/student")
public Student saveStudent ( @RequestBody Student student) {
	return service.saveStudent(student);
}
@GetMapping("/student/{sid}")
public Optional<Student> getStudentById(@PathVariable("sid") long sid) {
	return service.getStudentById(sid);
}
@PutMapping("/student/{sid}")
public Student updateStudent( @RequestBody Student student,@PathVariable("sid") long sid) {
return service.updateStudent(student, sid);	
}
@DeleteMapping("/student/{sid}")
public void deleteCustomer(@PathVariable("sid") long sid) {
	service.deleteCustomer(sid);
}
}

	
