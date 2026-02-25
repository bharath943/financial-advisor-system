package com.example.financialsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.financialsystem.model.FinancialAdvisor;

public interface FinancialAdvisorRepository extends JpaRepository<FinancialAdvisor, Long> {
}
