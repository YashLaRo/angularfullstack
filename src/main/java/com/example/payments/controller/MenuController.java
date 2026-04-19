package com.example.payments.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.payments.entity.Menu;
import com.example.payments.service.MenuService;

@RestController
public class MenuController {
	@Autowired MenuService menuService;
	@GetMapping("/allMenus")
	public ResponseEntity<List<Menu>> getAllMenus() {
		return ResponseEntity.ok(menuService.getAllMenus());
	}
}
