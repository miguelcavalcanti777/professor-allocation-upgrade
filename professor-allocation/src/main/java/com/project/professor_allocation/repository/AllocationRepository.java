package com.project.professor_allocation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.professor_allocation.entity.Allocation_Entity;

public interface AllocationRepository extends JpaRepository<Allocation_Entity, Long> {

}