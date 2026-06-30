package com.Aadi.StudentManagementSystem.serviceImpl;

import java.util.List;


import javax.print.DocFlavor;
import javax.print.DocPrintJob;
import javax.print.PrintService;
import javax.print.ServiceUIFactory;
import javax.print.attribute.Attribute;
import javax.print.attribute.AttributeSet;
import javax.print.attribute.PrintServiceAttribute;
import javax.print.attribute.PrintServiceAttributeSet;
import javax.print.event.PrintServiceAttributeListener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.Aadi.StudentManagementSystem.entity.Student;
import com.Aadi.StudentManagementSystem.service.StudentService;

@Service
public class ServiceImpl  implements StudentService {

	@Autowired
	com.Aadi.StudentManagementSystem.repository.Studentrepository Studentrepository;
	
	@Override
	public List<Student> getAllStudent() {
		
		List<Student> list=Studentrepository.findAll();
		return  list;
	}


	@Override
	public void saveStudent(Student student) {
	    Studentrepository.save(student);
	}


	@Override
	public Student getById(int id) {
		
		return Studentrepository.findById(id).get();
	}


	@Override
	public void deleteById(int id) {
		Studentrepository.deleteById(id);
		
	}


	@Override
	public List<Student> searchStudents(String keyword) {
	    return Studentrepository.findByFirstNameContainingIgnoreCase(keyword);
	}


	@Override
	public Page<Student> getStudentsPage(int pageNo) { //page add kely data 5 data
		
		int pageSize = 5; // एका page मध्ये किती records

	    Pageable pageable = PageRequest.of(pageNo, pageSize);

	    return Studentrepository.findAll(pageable);
	}

	
	

	
}
