package com.email.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.email.model.EmailRequest;
import com.email.service.EmailService;

@RestController
@CrossOrigin
public class EmailController {

	
	@Autowired
	private EmailService emailService;
	
	@RequestMapping("/welcome")
	public String welcome() {
		return "Hello ... this is email api";
	}
	
	@RequestMapping(value = "/sendEmail", method = RequestMethod.POST)
	private ResponseEntity<?> sendEmail(@RequestBody EmailRequest emailRequest){
		
		System.out.println(emailRequest);
		boolean result = this.emailService.sendEmail(emailRequest.getSubject(), emailRequest.getMessage(), emailRequest.getTo());
		if (result) {
			return new ResponseEntity<>("Email sent successfully ", HttpStatus.OK);
		}else {
			return new ResponseEntity<>("Email not sent .... ", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
