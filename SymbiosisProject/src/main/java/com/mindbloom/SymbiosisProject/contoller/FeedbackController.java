package com.mindbloom.SymbiosisProject.contoller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mindbloom.SymbiosisProject.model.Adminlogin;
import com.mindbloom.SymbiosisProject.model.Feedback;
import com.mindbloom.SymbiosisProject.service.FeedbackService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api")
public class FeedbackController {

    @Autowired
    private FeedbackService fs;

    @GetMapping("/Feedback")
    public List<Feedback> getAllEmps() {
        List<Feedback> ls = fs.getAll();
        return ls;
    }

    @PostMapping("/Feedback")
    public ResponseEntity<Feedback> addEmp(@Valid @RequestBody Feedback f) {
    	Feedback em = fs.insert(f);
        return new ResponseEntity<>(em, HttpStatus.CREATED);
    }
    
    @DeleteMapping("/Feedback{id}")
    public ResponseEntity<Void> del(@PathVariable("id") int id) {
        fs.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    @PutMapping("/Feedback{id}")
    public ResponseEntity<Feedback> update(@PathVariable("id") int id, @RequestBody Feedback emp) {
    	Feedback em = fs.update(emp);
        return new ResponseEntity<Feedback>(em, HttpStatus.OK);
    }
    
    @GetMapping("/Feedback{id}")
    public ResponseEntity<Feedback> search(@PathVariable("id") int id) {
    	Feedback em = fs.search(id);
        return new ResponseEntity<>(em, HttpStatus.OK);
    }
    
    @GetMapping("/Feedback/{emailid}/{password}")
    public ResponseEntity<List<Feedback>> login(@PathVariable("id") String emailid) 
    {
		List<Feedback> em = fs.login(emailid);
        return new ResponseEntity<List<Feedback>>(em, HttpStatus.OK);
    }
}