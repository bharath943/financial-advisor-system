package com.example.financialsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.financialsystem.model.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
