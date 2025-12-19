package com.fullstack.landingpage.repository;




import org.springframework.data.jpa.repository.JpaRepository;
import com.fullstack.landingpage.model.Newsletter;

public interface NewsletterRepository extends JpaRepository<Newsletter, Long> {
}
