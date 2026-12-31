package com.example.student.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;

// Methods are synchronized because ArrayList is not safe for concurrent requests
@Service
public class StudentService {

	private final StudentRepository studentRepository;

	public StudentService(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	public synchronized Student addStudent(Student student) {
		// RULE-004
		if (studentRepository.existsByEmail(student.getEmail())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
		}
		return studentRepository.save(student);
	}

	public synchronized List<Student> getAllStudents() {
		return studentRepository.findAll();
	}

	public synchronized Student getStudentById(Long id) {
		// RULE-006
		return studentRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
	}

	public synchronized void deleteStudent(Long id) {
		studentRepository.delete(getStudentById(id));
	}
}
