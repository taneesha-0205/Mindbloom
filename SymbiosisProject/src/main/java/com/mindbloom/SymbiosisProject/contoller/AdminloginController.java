package com.mindbloom.SymbiosisProject.contoller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mindbloom.SymbiosisProject.model.Adminlogin;
import com.mindbloom.SymbiosisProject.service.AdminloginService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api")
public class AdminloginController {

    @Autowired
    private AdminloginService as;

    @GetMapping("/Adminlogin")
    public List<Adminlogin> getAllEmps() {
        List<Adminlogin> ls = as.getAll();
        return ls;
    }

    @PostMapping("/Adminlogin")
    public ResponseEntity<Adminlogin> addEmp(@Valid @RequestBody Adminlogin a) {
    	Adminlogin em = as.insert(a);
        return new ResponseEntity<>(em, HttpStatus.CREATED);
    }
    
    @DeleteMapping("/Adminlogin{id}")
    public ResponseEntity<Void> del(@PathVariable("id") int id) {
        as.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    @PutMapping("/Adminlogin{id}")
    public ResponseEntity<Adminlogin> update(@PathVariable("id") int id, @RequestBody Adminlogin emp) {
    	Adminlogin em = as.update(emp);
        return new ResponseEntity<Adminlogin>(em, HttpStatus.OK);
    }
    
    @GetMapping("/Adminlogin{id}")
    public ResponseEntity<Adminlogin> search(@PathVariable("id") int id) {
    	Adminlogin em = as.search(id);
        return new ResponseEntity<>(em, HttpStatus.OK);
    }
    
    @GetMapping("/Adminlogin/{emailid}/{password}")
    public ResponseEntity<List<Adminlogin>> login(@PathVariable("emailid") String emailid,@PathVariable("password")String password) 
    {
		List<Adminlogin> em = as.login(emailid, password);
        return new ResponseEntity<List<Adminlogin>>(em, HttpStatus.OK);
    }
}


