package com.mindbloom.SymbiosisProject.service;

import java.util.List;

import com.mindbloom.SymbiosisProject.model.Adminlogin;

public interface AdminloginService {

	Adminlogin insert(Adminlogin a);

	Adminlogin update(Adminlogin a);

	void delete(int id);

	Adminlogin search(int id);

	List<Adminlogin> getAll();

	List<Adminlogin> login(String emailId, String password);
}