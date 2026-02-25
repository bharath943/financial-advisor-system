package com.example.financialsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.financialsystem.model.Security;

public interface SecurityRepository extends JpaRepository<Security, Long> {
}
