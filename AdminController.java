package com.tattoo.ats.controller;



import com.tattoo.ats.model.Admin;
import com.tattoo.ats.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000") // React dev server
public class AdminController {

    @Autowired 
    private AdminRepository adminRepository;

    @PostMapping("/login")
    public String login(@RequestBody Admin admin) {
        Admin existing = adminRepository.findByUsername(admin.getUsername());
        if (existing != null && existing.getPassword().equals(admin.getPassword())) {
            return "success";
        }
        return "failure";
    }
    
    
}

