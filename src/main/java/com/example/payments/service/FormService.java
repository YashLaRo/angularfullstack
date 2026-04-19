package com.example.payments.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import com.example.payments.entity.Form;
import com.example.payments.repository.UserRepo;

@Service
public class FormService {
	@Autowired
	private UserRepo userRepository;
	@Autowired
    private MongoTemplate mongoTemplate;
	public Form savePerson(Form user) {
		return userRepository.save(user);
	}

	public List<Form> getFields(String userval) {
		String collectionName;
		switch (userval.toLowerCase()) {
		case "mobile":
			collectionName = "user"; 
			break;
		case "dth":
			collectionName = "dth"; 
			break;
		case "electricity":
			collectionName = "electricity"; 
			break;
		default:
			 throw new IllegalArgumentException("Invalid type: " + userval);
		}
		
		return mongoTemplate.findAll(Form.class, collectionName);
	}
}