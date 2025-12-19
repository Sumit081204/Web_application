package com.fullstack.landingpage.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fullstack.landingpage.model.client;

public interface ClientRepository extends JpaRepository<client, Long> {
}
