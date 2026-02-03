package com.org.studentservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.org.studentservice.model.Student;
import com.org.studentservice.response.StudentResponse;
import com.org.studentservice.service.StudentService;

@RestController
@RequestMapping("/studentservice/v1")
public class Studentcontroller {
	
	StudentService studentservice;
	Studentcontroller(StudentService studentservice){
		this.studentservice=studentservice;
	}
	
	@GetMapping()
	public List<Student> getallStudents(){
		return studentservice.getallStudent();
	}
	
	@GetMapping("/{id}")
	public StudentResponse getstudent(@PathVariable int id) {
		return studentservice.getStudentbyId(id);
	}
	@PutMapping("/insert")
	public Student registerstudent(@RequestBody Student student) {
		return studentservice.insertstudent(student);
	}

}
