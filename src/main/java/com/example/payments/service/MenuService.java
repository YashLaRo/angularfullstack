package com.example.payments.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.payments.entity.Menu;
import com.example.payments.repository.MenuRepo;
@Service
public class MenuService {
	
	@Autowired MenuRepo menuRepo;
	public List<Menu> getAllMenus() {
		return menuRepo.findAll();
	}

}
