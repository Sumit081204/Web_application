package com.fullstack.landingpage.controller;

import com.fullstack.landingpage.model.Newsletter;
import com.fullstack.landingpage.repository.NewsletterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/newsletter")
@CrossOrigin("*")
public class NewsletterController {

    @Autowired
    private NewsletterRepository repo;

    @PostMapping
    public Newsletter subscribe(@RequestBody Newsletter newsletter) {
        return repo.save(newsletter);
    }

    @GetMapping
    public List<Newsletter> getAll() {
        return repo.findAll();
    }
}
