package com.example.portfolio_server.repository;

import com.example.portfolio_server.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
