package com.fullstack.landingpage.repository;




import org.springframework.data.jpa.repository.JpaRepository;
import com.fullstack.landingpage.model.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
