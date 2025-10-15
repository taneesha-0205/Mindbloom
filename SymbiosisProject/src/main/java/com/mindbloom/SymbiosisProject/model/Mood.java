package com.mindbloom.SymbiosisProject.model;

import java.time.LocalDate;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank; 

@Entity

public class Mood {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "EmailId cannot be blank")
    @Email(message = "Invalid email id format")
    private String emailId; 

    // --- Validation applied to mood ---
    @NotBlank(message = "Mood cannot be blank")
    private String mood;

    // --- Validation applied to date ---
    @NotNull(message = "Date cannot be null")
    private LocalDate date;

    // --- Validation applied to score ---
    // @Pattern is generally not used for integers. Using @Min and @Max instead.
    @Min(value = 1, message = "Score must be at least 1")
    @Max(value = 10, message = "Score cannot exceed 10")
    private int score; 

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
   
}