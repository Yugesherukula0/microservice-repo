package com.org.studentservice.response;

import lombok.Data;

@Data
public class AddressResponse {
	
	int fno;
	String street;
	String city;
	String state; 
	long pincode;
	
}
