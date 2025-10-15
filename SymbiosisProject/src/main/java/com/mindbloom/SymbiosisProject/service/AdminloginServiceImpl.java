package com.mindbloom.SymbiosisProject.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Service;

import com.mindbloom.SymbiosisProject.exception.ResourceNotFoundException;
import com.mindbloom.SymbiosisProject.model.Adminlogin;
import com.mindbloom.SymbiosisProject.model.Mood;
import com.mindbloom.SymbiosisProject.repository.AdminloginRepository;

@Service
public class AdminloginServiceImpl implements AdminloginService {

    @Autowired
    @Qualifier("adminRepo")
    private AdminloginRepository repo;

    @Override
    public Adminlogin insert(Adminlogin a) {
        return repo.save(a);
    }

    @Override
    public Adminlogin update(Adminlogin a) {
        Optional<Adminlogin> existing = repo.findById(a.getAid());
        if (existing.isPresent()) {
            Adminlogin admin = existing.get();
            admin.setAid(a.getAid());
            admin.setPassword(a.getPassword());
            return repo.save(admin);
        } else {
            return null;
        }
    }

    @Override
    public void delete(int id) {
    	CrudRepository<Adminlogin, Long> adminRepo = null;
		Adminlogin a = adminRepo.findById((long) id).orElseThrow(
			    () -> new ResourceNotFoundException("Mood")
			);
		adminRepo.deleteById((long) id);
    }

    @Override
    public Adminlogin search(int id) {
    	CrudRepository<Adminlogin, Long> adminRepo = null;
    	Adminlogin a = adminRepo.findById((long) id).orElseThrow(
			    () -> new ResourceNotFoundException("Mood")
			);
		CrudRepository<Mood, Long> moodRepo1 = null;
		moodRepo1.deleteById((long) id);
		return a;
    }

    @Override
    public List<Adminlogin> getAll() {

		ListCrudRepository<Adminlogin, Integer> adminRepo = null;
		return adminRepo.findAll();
    }

    @Override
    public List<Adminlogin> login(String emailId, String password) {
        return repo.findAllByEmailidAndPassword(emailId, password);
    }
}
