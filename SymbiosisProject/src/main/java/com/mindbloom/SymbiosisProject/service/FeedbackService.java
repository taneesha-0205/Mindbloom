package com.mindbloom.SymbiosisProject.service;

import java.util.List;

import com.mindbloom.SymbiosisProject.model.Adminlogin;
import com.mindbloom.SymbiosisProject.model.Feedback;

public interface FeedbackService {

    Feedback insert(Feedback f);

    Feedback update(Feedback f);

    void delete(int id);

    Feedback search(int id);

    List<Feedback> getAll();
    
    List<Feedback> login(String emailId);
}

