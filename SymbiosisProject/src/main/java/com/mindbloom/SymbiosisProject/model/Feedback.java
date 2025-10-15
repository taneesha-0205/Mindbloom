package com.mindbloom.SymbiosisProject.model;

import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

	@Entity
	public class Feedback {

		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    // --- Validation for emailId ---
	    @NotBlank(message = "EmailId cannot be blank")
	    @Email(message = "Invalid email id format")
	    private String emailId; 


	    // --- Validation for rating score (assuming a 1 to 5 star rating) ---
	    @Min(value = 1, message = "Rating must be at least 1")
	    @Max(value = 5, message = "Rating cannot exceed 5")
	    private int rating;
	    

	    // --- Getters and Setters (Only for id, emailId, and rating) ---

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

	    public int getRating() {
	        return rating;
	    }

	    public void setRating(int rating) {
	        this.rating = rating;
	    }

	}