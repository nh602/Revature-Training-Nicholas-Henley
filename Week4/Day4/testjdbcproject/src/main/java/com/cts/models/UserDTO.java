package com.cts.models;

/**
 * Data Transfer Object for the Users table:
 * Users(id, email, firstname, lastname)
 * Carries user data between the database layer (JavaUtil) and callers.
 */
public class UserDTO {

	private long id;
	private String firstname;
	private String lastname;
	private String email;

	public UserDTO() {
	}

	public UserDTO(long id, String firstname, String lastname, String email) {
		this.id = id;
		this.firstname = firstname;
		this.lastname = lastname;
		this.email = email;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "UserDTO [id=" + id + ", firstname=" + firstname + ", lastname=" + lastname + ", email=" + email + "]";
	}
}

