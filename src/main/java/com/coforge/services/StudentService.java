package com.coforge.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.dao.StudentDao;
import com.coforge.entities.Student;
@Service
public class StudentService implements StudentServiceInterface {
	@Autowired
	private StudentDao dao;

	@Override
	public List<Student> getAllStudent() {
		// TODO Auto-generated method stub
		return dao.getAllStudent();
	}

	@Override
	public Student saveStudent(Student student) {
		// TODO Auto-generated method stub
		return dao.saveStudent(student);
	}

	@Override
	public Optional<Student> getStudentById(long id) {
		// TODO Auto-generated method stub
		return dao.getStudentById(id);
	}

	@Override
	public Student updateStudent(Student student, long sid) {
		// TODO Auto-generated method stub
		Student excustom= dao.getStudentById(sid).get();
				if(excustom!=null) {
					excustom.setSname(student.getSname());
					excustom.setAddress(student.getAddress());
					excustom.setCourse(student.getCourse());
					return dao.saveStudent(excustom);
				}
		return null;
	}

	@Override
	public void deleteCustomer(long sid) {
		// TODO Auto-generated method stub
		Student excustom=dao.getStudentById(sid).get();
		if(excustom!=null) {
			dao.deleteCustomer(sid);
			System.out.println("Customer deleted successfully");
		
	}
	

}}
