package com.mindbloom.SymbiosisProject.repository;

import java.util.List;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.mindbloom.SymbiosisProject.model.Feedback;

@Repository
@Qualifier("feedbackRepo")
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findAllByEmailId(String emailId);
}