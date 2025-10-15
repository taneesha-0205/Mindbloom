package com.mindbloom.SymbiosisProject.repository;

import java.util.List;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.mindbloom.SymbiosisProject.model.Mood;

@Repository
@Qualifier("moodRepo")
public interface MoodRepository extends JpaRepository<Mood, Long> {

    List<Mood> findAllByEmailId(String emailId);

    List<Mood> findByScoreGreaterThanEqual(int score);
}