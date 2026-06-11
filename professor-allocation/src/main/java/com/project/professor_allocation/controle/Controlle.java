package com.project.professor_allocation.controle;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.project.professor_allocation.entity.Allocation_Entity;
import com.project.professor_allocation.repository.AllocationRepository;
 


@RestController
public class Controlle{
	
	@Autowired
	private AllocationRepository repository;

	@GetMapping("/professor")
	public List<Allocation_Entity> todosAlocados() {
		return repository.findAll();
		
	}    
	@PostMapping
	public Allocation_Entity salvar(@RequestBody Allocation_Entity allocation) {
		return repository.save(allocation);
		
	}
	
}
