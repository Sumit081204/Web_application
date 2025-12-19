package com.fullstack.landingpage.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.fullstack.landingpage.model.Project;
import com.fullstack.landingpage.repository.ProjectRepository;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin("*")
public class ProjectController {

    @Autowired
    private ProjectRepository repo;

    @PostMapping
    public Project addProject(
            @RequestParam String name,
            @RequestParam String description,
            @RequestParam MultipartFile image
    ) throws IOException {

        String fileName = UUID.randomUUID() + "_" + image.getOriginalFilename();
        Path path = Paths.get("uploads/" + fileName);
        Files.createDirectories(path.getParent());
        Files.write(path, image.getBytes());

        Project p = new Project();
        p.setName(name);
        p.setDescription(description);
        p.setImageUrl("/uploads/" + fileName);

        return repo.save(p);
    }

    @GetMapping
    public List<Project> getAllProjects() {
        return repo.findAll();
    }
}
