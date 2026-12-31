package com.example.student.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Student {

	// RULE-005: the client cannot set the ID
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private Long id;

	// RULE-001
	@NotNull
	@Size(min = 3, max = 30)
	private String name;

	// RULE-002
	@NotNull
	@Min(18)
	@Max(60)
	private Integer age;

	// RULE-003: the pattern requires a dot in the domain
	@NotNull
	@Email(regexp = "[^@]+@[^@]+\\.[^@]+")
	private String email;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	// RULE-001: surrounding whitespace does not count toward the length
	public void setName(String name) {
		this.name = name == null ? null : name.strip();
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
