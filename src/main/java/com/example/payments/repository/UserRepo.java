package com.example.payments.repository;


import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.payments.entity.Form;

public interface UserRepo extends MongoRepository<Form, String>{
//	List<Form> findByName(String name);
}

