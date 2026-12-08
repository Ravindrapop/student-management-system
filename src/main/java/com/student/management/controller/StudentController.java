package com.student.management.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.management.dto.StudentRequest;
import com.student.management.dto.StudentResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/student")
public class StudentController {
	
	
	@GetMapping("/hello")
	public String hello() {
		return "Hi good morning all";
	}
	
	@PostMapping
	public ResponseEntity<StudentResponse> createStudent(@Valid @RequestBody StudentRequest request){
		
		
		System.out.println(request.name());
		
		return null;
		
	}
	
	
	

}
