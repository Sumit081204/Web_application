package com.fullstack.landingpage.repository;




import org.springframework.data.jpa.repository.JpaRepository;
import com.fullstack.landingpage.model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
