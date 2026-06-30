package com.Aadi.StudentManagementSystem.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.Aadi.StudentManagementSystem.entity.Student;

public interface StudentService {
	
	public List<Student> getAllStudent();

	public void saveStudent(Student student);
	
	public Student getById(int id);
	
	public void deleteById(int id);

	
	List<Student> searchStudents(String keyword);
	
	Page<Student> getStudentsPage(int pageNo);

}
