package com.project.professor_allocation.entity;
import java.time.LocalTime;
import java.time.DayOfWeek;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "allocation")
public class Allocation_Entity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "day", nullable = false)
	private DayOfWeek day;
	
	@Column(name = "start", nullable = false)
	private LocalTime start;

	@Column(name = "end", nullable = false)
	private LocalTime end;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "professor_id", nullable = false)
	private Professor_Entity profesor;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "course_id", nullable = false)
	private Course_Entity curso;
  	
	
	
	public Long getId() {
		return id;
	}



	public void setId(Long id) {
		this.id = id;
	}



	public DayOfWeek getDay() {
		return day;
	}



	public void setDay(DayOfWeek day) {
		this.day = day;
	}



	public LocalTime getStart() {
		return start;
	}



	public void setStart(LocalTime start) {
		this.start = start;
	}



	public LocalTime getEnd() {
		return end;
	}



	public void setEnd(LocalTime end) {
		this.end = end;
	}



	public Professor_Entity getProfesor() {
		return profesor;
	}



	public void setProfesor(Professor_Entity profesor) {
		this.profesor = profesor;
	}



	public Course_Entity getCurso() {
		return curso;
	}



	public void setCurso(Course_Entity curso) {
		this.curso = curso;
	}



	@Override
	public String toString() {
		return "Allocation_Entity [id=" + id + ", day=" + day + ", start=" + start + ", end=" + end + ", profesor="
				+ profesor + ", curso=" + curso + "]";
	}
	
	

	
}
