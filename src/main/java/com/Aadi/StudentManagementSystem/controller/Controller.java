package com.Aadi.StudentManagementSystem.controller;

import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.Aadi.StudentManagementSystem.entity.Student;
import com.Aadi.StudentManagementSystem.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.validation.BindingResult;

@org.springframework.stereotype.Controller
public class Controller {
	
	@Autowired
 private StudentService service;
	
	// add kel
	@GetMapping("/home")
	public String homeRedirect() {
	    return "redirect:/page/0";
	}
	  
	// loginControll mule comment kel
//	@GetMapping("/home")
//	public String home() {
//		
//		return "home"; // this is html page
//		
	//}
	
	@GetMapping("/students")//yach navacha database bnla ani name email value browesr vr distat
	public String getAllStudents(Model model) {
		model.addAttribute("students", service.getAllStudent());//students html navach page asel techa data dakhvaych kam ha krel.
		return "students";
	}
	
	@GetMapping("/students/new")
	public String createStudentForm(Model model) {// model used Form ला data पाठवण्यासाठी.
		Student student=new Student();//to hold the student obj.
		model.addAttribute("student",student);
		return "create-student";
	}
	
	
	    //savestu old
//	@PostMapping("/students")
//	public String saveStudent(@ModelAttribute("student") Student student) {
//		service.saveStudent(student);
//		return "redirect:/students";
//		}
	
	//mi takla
	
	
	@PostMapping("/students")
	public String saveStudent(@Valid @ModelAttribute("student") Student student,
	                          BindingResult result,
	                          RedirectAttributes redirectAttributes) {

	    if (result.hasErrors()) {
	        return "create-student";
	    }

	    service.saveStudent(student);

	    redirectAttributes.addFlashAttribute("success", "Student Added");

	    //return "redirect:/students";

        return "redirect:/page/0";
	}
//	@PostMapping("/students")
//	public String saveStudent(@ModelAttribute("student") Student student,
//	                          RedirectAttributes redirectAttributes) {
//
//	    service.saveStudent(student);
//
//	    redirectAttributes.addFlashAttribute("success", "Student Added");
//
//	    return "redirect:/students";
//	}
	
	
	@GetMapping("/students/edit/{id}")
	public String  editStudentForm(@PathVariable int id,Model model){
		model.addAttribute("student", service.getById(id));
		
		return "edit_student";
		
	}
	
	
	  //update old
//	@PostMapping("/students/edit/{id}")
//	public String updateStudent(@PathVariable int id,@ModelAttribute("student") Student student) {
//
//	    Student existingStudent = service.getById(id);
//
//	    existingStudent.setFirstName(student.getFirstName());
//	    existingStudent.setLastName(student.getLastName());
//	    existingStudent.setEmail(student.getEmail());
//
//	    service.saveStudent(existingStudent);
//
//	    return "redirect:/students";
//	}
	
//	@GetMapping("/students/{id}")
//	public String deleteById(@PathVariable int id)
//	{
//		service.deleteById(id);
//		return "redirect:/students";
//	}
	
	         //mi takla
	
	@PostMapping("/students/edit/{id}")
	public String updateStudent(@PathVariable int id,
	                            @Valid @ModelAttribute("student") Student student,
	                            BindingResult result,
	                            RedirectAttributes redirectAttributes) {

	    if (result.hasErrors()) {
	        return "edit_student";
	    }

	    Student existingStudent = service.getById(id);

	    existingStudent.setFirstName(student.getFirstName());//ha data update vr disnya sathi
	    existingStudent.setLastName(student.getLastName());
	    existingStudent.setEmail(student.getEmail());
	    existingStudent.setMobileNo(student.getMobileNo());
	    existingStudent.setAddress(student.getAddress());
	    existingStudent.setGender(student.getGender());
	    existingStudent.setDateOfBirth(student.getDateOfBirth());
	    existingStudent.setCourse(student.getCourse());
	    existingStudent.setBranch(student.getBranch());
	    existingStudent.setYear(student.getYear());
	    existingStudent.setRollNo(student.getRollNo());

	    service.saveStudent(existingStudent);

	    redirectAttributes.addFlashAttribute("success", "Student Updated");

	    //return "redirect:/students";
	    return "redirect:/page/0";
	}
	
	
	//mi takla
	@GetMapping("/students/{id}")
	public String deleteById(@PathVariable int id,
	                         RedirectAttributes redirectAttributes) {

	    service.deleteById(id);

	    redirectAttributes.addFlashAttribute(
	            "success",
	            "Student Deleted"
	    );

	    //return "redirect:/students";

          return "redirect:/page/0";
	}
	
	
	@GetMapping("/students/search")
	public String searchStudents(@RequestParam("keyword") String keyword,
	                             Model model) {

	    List<Student> students = service.searchStudents(keyword);

	    model.addAttribute("students", students);

	    return "students";
	}
	
	//page add kely
	@GetMapping("/page/{pageNo}")
	public String getStudents(@PathVariable int pageNo, Model model) {

	    Page<Student> page = service.getStudentsPage(pageNo);

	    model.addAttribute("students", page.getContent());
	    model.addAttribute("currentPage", pageNo);
	    model.addAttribute("totalPages", page.getTotalPages());

	    return "students";
	}
	
	
	
	

}

	
	

