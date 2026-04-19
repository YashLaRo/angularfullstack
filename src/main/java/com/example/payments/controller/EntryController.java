package com.example.payments.controller;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.payments.entity.Form;
import com.example.payments.service.FormService;



@RestController
public class EntryController {
	@Autowired private FormService formService;
	@PostMapping("/form")
	public Form createForm(@RequestBody Form form) {
	        return formService.savePerson(form);
	    }
	
	@PostMapping("/allForm")
	public List<Form> getField(@RequestBody Map<String, String> request) {
		String type = request.get("type");
	    return formService.getFields(type);
	}
	@PostMapping("/allFormData")
	public List<Form> getField(@RequestBody Map<String, String> request) {
		String type = request.get("type");
	    return formService.getFields(type);
	}

}
 