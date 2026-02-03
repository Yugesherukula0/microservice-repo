package com.org.addressservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.org.addressservice.model.Address;
import com.org.addressservice.service.Addressservice;


@RestController
@RequestMapping("/address/v1")
public class AddressController {
	
	Addressservice addressserv;
	public AddressController(Addressservice addressserv) {
		this.addressserv=addressserv;
	}
	
	@GetMapping("/{id}")
	public Address getaddressbyid(@PathVariable int id) {
		return addressserv.getaddressbyId(id);
		
	}

}
