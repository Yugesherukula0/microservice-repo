package com.org.studentservice.response;

import lombok.Data;

@Data
public class StudentResponse {
	
	int sid;
	String fname;
	String lname;
	int age;
	String Email;
	
	AddressResponse address;

}
