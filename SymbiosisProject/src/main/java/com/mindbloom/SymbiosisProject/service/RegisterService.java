package com.mindbloom.SymbiosisProject.service;



import java.util.List;

import com.mindbloom.SymbiosisProject.model.Register;

public interface RegisterService {
	Register insert(Register r);
	void delete(int id);
	Register search(int id);
	Register update(int id,Register r);
	List<Register> getAll();
	List<Register>login(String email,String password);
	Register searchByEmail (String email);
}
