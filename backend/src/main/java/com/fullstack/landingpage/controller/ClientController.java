package com.fullstack.landingpage.controller;

import com.fullstack.landingpage.model.client;
import com.fullstack.landingpage.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin("*")
public class ClientController {

    @Autowired
    private ClientRepository repo;

    @PostMapping
    public client addClient(
            @RequestParam String name,
            @RequestParam String description,
            @RequestParam String designation,
            @RequestParam MultipartFile image
    ) throws IOException {

        String fileName = UUID.randomUUID() + "_" + image.getOriginalFilename();
        Path path = Paths.get("uploads/" + fileName);
        Files.createDirectories(path.getParent());
        Files.write(path, image.getBytes());

        client c = new client();
        c.setName(name);
        c.setDescription(description);
        c.setDesignation(designation);
        c.setImageUrl("/uploads/" + fileName);

        return repo.save(c);
    }

    @GetMapping
    public List<client> getAllClients() {
        return repo.findAll();
    }
}
