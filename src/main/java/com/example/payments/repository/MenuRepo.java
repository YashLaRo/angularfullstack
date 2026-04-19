package com.example.payments.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.payments.entity.Menu;

public interface MenuRepo extends MongoRepository<Menu, String>{

}
