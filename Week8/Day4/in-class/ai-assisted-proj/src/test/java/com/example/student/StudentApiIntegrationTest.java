package com.example.student;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.HashMap;
import java.util.Map;

import com.jayway.jsonpath.JsonPath;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import tools.jackson.databind.json.JsonMapper;

// Expected results come from SPEC.md.
// @DirtiesContext gives every test a new, empty in-memory repository.
@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class StudentApiIntegrationTest {

	private static final String EXISTING_EMAIL = "existing@example.com";

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private JsonMapper jsonMapper;

	private long existingId;

	@BeforeEach
	void createExistingStudent() throws Exception {
		existingId = createStudent(student("Existing", 30, EXISTING_EMAIL));
	}

	// RULE-001: name

	@ParameterizedTest(name = "length {0}")
	@ValueSource(ints = { 3, 30 })
	@DisplayName("RULE-001: accepts a name at the length limits")
	void acceptsNameAtLimits(int length) throws Exception {
		postStudent(student("a".repeat(length), 25, "new@example.com"))
				.andExpect(status().isCreated());
	}

	@ParameterizedTest(name = "[{0}]")
	@NullSource
	@ValueSource(strings = { "", "     ", "ab", "  ab  ", "abcdefghijklmnopqrstuvwxyzabcde" })
	@DisplayName("RULE-001: rejects a missing, blank, too short or too long name")
	void rejectsInvalidName(String name) throws Exception {
		assertRejected(student(name, 25, "new@example.com"), 400);
	}

	@Test
	@DisplayName("RULE-001: surrounding whitespace does not count toward the maximum length")
	void ignoresSurroundingWhitespace() throws Exception {
		postStudent(student("  " + "a".repeat(30) + "  ", 25, "new@example.com"))
				.andExpect(status().isCreated());
	}

	// RULE-002: age

	@ParameterizedTest(name = "age {0}")
	@ValueSource(ints = { 18, 60 })
	@DisplayName("RULE-002: accepts an age at the limits")
	void acceptsAgeAtLimits(int age) throws Exception {
		postStudent(student("Alice", age, "new@example.com"))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.age").value(age));
	}

	@ParameterizedTest(name = "age {0}")
	@NullSource
	@ValueSource(doubles = { 17, 61, 60.9 })
	@DisplayName("RULE-002: rejects a missing, out of range or non-integer age")
	void rejectsInvalidAge(Double age) throws Exception {
		// Send whole numbers as integers, so 17 is not sent as 17.0
		Number value = age == null ? null : age % 1 == 0 ? (Number) age.intValue() : age;
		assertRejected(student("Alice", value, "new@example.com"), 400);
	}

	// RULE-003: email

	@ParameterizedTest(name = "[{0}]")
	@NullSource
	@ValueSource(strings = { "", "   ", "user.example.com", "user@", "@example.com", "user@example" })
	@DisplayName("RULE-003: rejects a missing or invalid email")
	void rejectsInvalidEmail(String email) throws Exception {
		assertRejected(student("Alice", 25, email), 400);
	}

	@Test
	@DisplayName("RULE-003: accepts a valid email")
	void acceptsValidEmail() throws Exception {
		postStudent(student("Alice", 25, "user@example.com"))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.email").value("user@example.com"));
	}

	// RULE-004: duplicate email

	@ParameterizedTest(name = "{0}")
	@ValueSource(strings = { EXISTING_EMAIL, "EXISTING@EXAMPLE.COM", "Existing@Example.com" })
	@DisplayName("RULE-004: rejects a duplicate email in any letter case")
	void rejectsDuplicateEmail(String email) throws Exception {
		assertRejected(student("Alice", 25, email), 409);
	}

	// RULE-005: generated ID

	@Test
	@DisplayName("RULE-005: generates a unique ID for each student")
	void generatesUniqueIds() throws Exception {
		long first = createStudent(student("Alice", 25, "alice@example.com"));
		long second = createStudent(student("Bob", 26, "bob@example.com"));

		assertNotEquals(existingId, first);
		assertNotEquals(existingId, second);
		assertNotEquals(first, second);
	}

	@Test
	@DisplayName("RULE-005: ignores an ID sent in a POST request")
	void ignoresClientId() throws Exception {
		Map<String, Object> request = student("Alice", 25, "alice@example.com");
		request.put("id", existingId);

		assertNotEquals(existingId, createStudent(request));
		mockMvc.perform(get("/students/{id}", existingId))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.name").value("Existing"));
	}

	// RULE-005 and the success status codes: retrieval and deletion by generated ID

	@Test
	@DisplayName("RULE-005: retrieves a student by the generated ID with 200")
	void retrievesStudentById() throws Exception {
		mockMvc.perform(get("/students/{id}", existingId))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(existingId))
				.andExpect(jsonPath("$.name").value("Existing"))
				.andExpect(jsonPath("$.age").value(30))
				.andExpect(jsonPath("$.email").value(EXISTING_EMAIL));
	}

	@Test
	@DisplayName("RULE-005: lists all students with 200")
	void retrievesAllStudents() throws Exception {
		createStudent(student("Alice", 25, "alice@example.com"));

		mockMvc.perform(get("/students"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(2));
	}

	@Test
	@DisplayName("RULE-006: deletes an existing student with 204, then returns 404")
	void deletesStudent() throws Exception {
		mockMvc.perform(delete("/students/{id}", existingId))
				.andExpect(status().isNoContent());

		mockMvc.perform(get("/students/{id}", existingId))
				.andExpect(status().isNotFound());
		mockMvc.perform(delete("/students/{id}", existingId))
				.andExpect(status().isNotFound());
	}

	// RULE-006 and RULE-007: unknown ID

	@Test
	@DisplayName("RULE-006, RULE-007: GET of an unknown ID returns 404 and changes nothing")
	void getUnknownId() throws Exception {
		String before = allStudents();

		mockMvc.perform(get("/students/{id}", existingId + 999))
				.andExpect(status().isNotFound());

		assertEquals(before, allStudents());
	}

	@Test
	@DisplayName("RULE-006, RULE-007: DELETE of an unknown ID returns 404 and changes nothing")
	void deleteUnknownId() throws Exception {
		String before = allStudents();

		mockMvc.perform(delete("/students/{id}", existingId + 999))
				.andExpect(status().isNotFound());

		assertEquals(before, allStudents());
	}

	// Helpers

	// A HashMap is used because it allows null values
	private Map<String, Object> student(String name, Number age, String email) {
		Map<String, Object> student = new HashMap<>();
		student.put("name", name);
		student.put("age", age);
		student.put("email", email);
		return student;
	}

	private ResultActions postStudent(Map<String, Object> student) throws Exception {
		return mockMvc.perform(post("/students")
				.contentType(MediaType.APPLICATION_JSON)
				.content(jsonMapper.writeValueAsString(student)));
	}

	private long createStudent(Map<String, Object> student) throws Exception {
		String response = postStudent(student)
				.andExpect(status().isCreated())
				.andReturn().getResponse().getContentAsString();
		return ((Number) JsonPath.read(response, "$.id")).longValue();
	}

	private String allStudents() throws Exception {
		return mockMvc.perform(get("/students"))
				.andExpect(status().isOk())
				.andReturn().getResponse().getContentAsString();
	}

	// RULE-007: a rejected request must leave the stored records as they were
	private void assertRejected(Map<String, Object> student, int expectedStatus) throws Exception {
		String before = allStudents();

		postStudent(student).andExpect(status().is(expectedStatus));

		assertEquals(before, allStudents());
	}
}
