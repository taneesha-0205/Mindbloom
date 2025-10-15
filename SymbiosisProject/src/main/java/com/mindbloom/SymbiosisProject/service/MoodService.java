package com.mindbloom.SymbiosisProject.service;

import java.util.List;

import com.mindbloom.SymbiosisProject.model.Adminlogin;
import com.mindbloom.SymbiosisProject.model.Mood;

public interface MoodService {

    Mood insert(Mood m);

    Mood update(Mood m);

    Mood search(int id);

    List<Mood> getAll();

	void delete(int id);
	
	List<Mood> login(String emailId);
}


