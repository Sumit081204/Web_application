package com.fullstack.landingpage.controller;

import com.fullstack.landingpage.model.Contact;
import com.fullstack.landingpage.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin("*")
public class ContactController {

    @Autowired
    private ContactRepository repo;

    @PostMapping
    public Contact saveContact(@RequestBody Contact contact) {
        return repo.save(contact);
    }

    @GetMapping
    public List<Contact> getAllContacts() {
        return repo.findAll();
    }
}
