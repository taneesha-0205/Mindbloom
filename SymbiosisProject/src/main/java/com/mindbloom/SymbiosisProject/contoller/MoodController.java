package com.mindbloom.SymbiosisProject.contoller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mindbloom.SymbiosisProject.model.Adminlogin;
import com.mindbloom.SymbiosisProject.model.Mood;
import com.mindbloom.SymbiosisProject.service.MoodService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api")
public class MoodController {

    @Autowired
    
    private MoodService ms;

    @GetMapping("/Mood")
    public List<Mood> getAllEmps() {
        List<Mood> ls = ms.getAll();
        return ls;
    }

    @PostMapping("/Mood")
    public ResponseEntity<Mood> addEmp(@Valid @RequestBody Mood f) {
    	Mood em = ms.insert(f);
        return new ResponseEntity<Mood>(em, HttpStatus.CREATED);
    }
    
    @DeleteMapping("/Mood{id}")
    public ResponseEntity<Mood> del(@PathVariable("id") int id) {
        ms.delete(id);
        return new ResponseEntity<Mood>(HttpStatus.NO_CONTENT);
    }
    
    @PutMapping("/Mood{id}")
    public ResponseEntity<Mood> update(@PathVariable("id") int id, @RequestBody Mood emp) {
    	Mood em = ms.update(emp);
        return new ResponseEntity<Mood>(em, HttpStatus.OK);
    }
    
    @GetMapping("/Mood{id}")
    public ResponseEntity<Mood> search(@PathVariable("id") int id) {
    	Mood em = ms.search(id);
        return new ResponseEntity<Mood>(em, HttpStatus.OK);
    }
    
    @GetMapping("/Mood/{emailid}")
    public ResponseEntity<List<Mood>> login(@PathVariable("id") String emailId) 
    {
		List<Mood> em = ms.login(emailId);
        return new ResponseEntity<List<Mood>>(em, HttpStatus.OK);
    }
}
