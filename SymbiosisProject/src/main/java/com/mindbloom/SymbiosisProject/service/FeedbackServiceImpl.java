package com.mindbloom.SymbiosisProject.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.mindbloom.SymbiosisProject.exception.ResourceNotFoundException;
import com.mindbloom.SymbiosisProject.model.Feedback;
import com.mindbloom.SymbiosisProject.repository.FeedbackRepository;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    @Autowired
    @Qualifier("feedbackRepo")
    private FeedbackRepository repo;

    @Override
    public Feedback insert(Feedback f) {
        return repo.save(f);
    }

    @Override
    public Feedback update(Feedback f) {
        Optional<Feedback> existing = repo.findById(f.getId());
        if (existing.isPresent()) {
            Feedback feedback = existing.get();
            feedback.setEmailId(f.getEmailId());
            feedback.setRating(f.getRating());
            return repo.save(feedback);
        } else {
            return null;
        }
    }

    @Override
    public void delete(int id) {
        repo.findById((long) id).orElseThrow(
            () -> new ResourceNotFoundException("Feedback")
        );
        repo.deleteById((long) id);
    }

    @Override
    public Feedback search(int id) {
        Feedback f = repo.findById((long) id).orElseThrow(
            () -> new ResourceNotFoundException("Feedback")
        );
        return f;
    }

    @Override
    public List<Feedback> getAll() {
        return repo.findAll();
    }

    @Override
    public List<Feedback> login(String emailId) {
        // TODO Auto-generated method stub
        return null;
    }
}