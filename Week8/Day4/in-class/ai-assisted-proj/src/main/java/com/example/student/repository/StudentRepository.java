package com.example.student.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.student.model.Student;

@Repository
public class StudentRepository {

	private final List<Student> students = new ArrayList<>();
	private long nextId = 1;

	public Student save(Student student) {
		student.setId(nextId++);
		students.add(student);
		return student;
	}

	public List<Student> findAll() {
		return List.copyOf(students);
	}

	public Optional<Student> findById(Long id) {
		return students.stream()
				.filter(student -> student.getId().equals(id))
				.findFirst();
	}

	public boolean existsByEmail(String email) {
		return students.stream()
				.anyMatch(student -> student.getEmail().equalsIgnoreCase(email));
	}

	public void delete(Student student) {
		students.remove(student);
	}
}
