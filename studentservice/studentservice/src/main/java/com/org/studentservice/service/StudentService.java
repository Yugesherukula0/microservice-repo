package com.org.studentservice.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.org.studentservice.model.Student;
import com.org.studentservice.repo.StudentRepo;
import com.org.studentservice.response.AddressResponse;
import com.org.studentservice.response.StudentResponse;

@Service
public class StudentService {

	StudentRepo studentrepo;
	
	@Autowired
	ModelMapper modelMapper;
	
	@Autowired
	RestTemplate resttemplate;
	
	public StudentService(StudentRepo studentrepo) {
		this.studentrepo=studentrepo;
	}
	
	
	public List<Student> getallStudent(){
		return studentrepo.findAll();
	}
	
	public StudentResponse getStudentbyId(int id) {
		Student student = studentrepo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
		StudentResponse studentresponse=modelMapper.map(student, StudentResponse.class);
		AddressResponse addressresponse=resttemplate
				.getForObject("http://localhost:8181/address/v1/{id}", AddressResponse.class,id);
		studentresponse.setAddress(addressresponse);
		return studentresponse;
	}
	
	public Student insertstudent(Student student) {
		return studentrepo.save(student);
	}
}
