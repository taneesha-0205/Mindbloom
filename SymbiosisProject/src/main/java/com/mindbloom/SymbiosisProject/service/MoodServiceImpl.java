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
import com.mindbloom.SymbiosisProject.model.Feedback;
import com.mindbloom.SymbiosisProject.model.Mood;
import com.mindbloom.SymbiosisProject.repository.MoodRepository;

import aj.org.objectweb.asm.commons.Method;

@Service
public class MoodServiceImpl implements MoodService {
	private static final ListCrudRepository<Mood, Long> Repo = null;
	@Autowired
    @Qualifier("moodRepo")
    private MoodRepository repo;

	@Override
    public Mood insert(Mood m) {
        return repo.save(m);
    }
	
	@Override
	public Mood update(Mood m) {
	    Optional<Mood> existing = repo.findById(m.getId());
	    if (existing.isPresent()) {
	        Mood mood = existing.get();
	        mood.setEmailId(m.getEmailId());
	        mood.setDate(m.getDate());
	        mood.setMood(m.getMood());
	        mood.setScore(m.getScore());
	        return repo.save(mood);
	    } else {
	        return null;
	    }
	}

	@Override
	public void delete(int id) {
		CrudRepository<Mood, Long> moodRepo = null;
		Mood m = moodRepo.findById((long) id).orElseThrow(
			    () -> new ResourceNotFoundException("Mood")
			);
		moodRepo.deleteById((long) id);
	}

	@Override
	public Mood search(int id) {
		
		CrudRepository<Mood, Long> moodRepo = null;
		Mood m = moodRepo.findById((long) id).orElseThrow(
			    () -> new ResourceNotFoundException("Mood")
			);
		CrudRepository<Mood, Long> moodRepo1 = null;
		moodRepo1.deleteById((long) id);
		return m;
	}

	@Override
	public List<Mood> getAll() {
		
		ListCrudRepository<Mood, Long> moodRepo = null;
		return moodRepo.findAll();
	}
	
	@Override
    public List<Mood> login(String emailId) {
        // TODO Auto-generated method stub
        return null;
    }

	 
}
