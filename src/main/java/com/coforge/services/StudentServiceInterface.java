package com.coforge.services;

import java.util.List;
import java.util.Optional;

import com.coforge.entities.Student;

public interface StudentServiceInterface {
	public List<Student> getAllStudent();
	public Student saveStudent(Student student);
	public Optional<Student> getStudentById(long id);
	public Student updateStudent(Student student,long sid);
	public void deleteCustomer(long sid);


}
