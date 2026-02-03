package com.org.addressservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.org.addressservice.model.Address;
import com.org.addressservice.repo.Addressrepo;


@Service
public class Addressservice {
	Addressrepo addressrepo;
	
	Addressservice(Addressrepo addressrepo){
		this.addressrepo=addressrepo;
	}
	
	
	public List<Address> getalladdress(){
		return addressrepo.findAll();
	}
	
	public Address getaddressbyId(int id) {
		return addressrepo.findAddressByStudentId(id).orElseThrow(() -> new RuntimeException("Student not found"));
	}
}
