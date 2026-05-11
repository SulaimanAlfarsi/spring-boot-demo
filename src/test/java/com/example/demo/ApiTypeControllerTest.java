package com.example.demo;

import static org.hamcrest.Matchers.contains;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ApiTypeControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void convertsStringRequestParam() throws Exception {
		mockMvc.perform(get("/api/types/string").param("name", "Ali"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.value").value("Ali"));
	}

	@Test
	void convertsIntegerRequestParam() throws Exception {
		mockMvc.perform(get("/api/types/integer").param("age", "25"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.value").value(25));
	}

	@Test
	void convertsLongRequestParam() throws Exception {
		mockMvc.perform(get("/api/types/long").param("id", "10000000000"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.value").value(10000000000L));
	}

	@Test
	void convertsDoubleRequestParam() throws Exception {
		mockMvc.perform(get("/api/types/double").param("price", "19.99"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.value").value(19.99));
	}

	@Test
	void convertsBooleanRequestParam() throws Exception {
		mockMvc.perform(get("/api/types/boolean").param("active", "true"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.value").value(true));
	}

	@Test
	void convertsDateRequestParam() throws Exception {
		mockMvc.perform(get("/api/types/date").param("date", "2026-05-11"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.value").value("2026-05-11"));
	}

	@Test
	void convertsEnumRequestParam() throws Exception {
		mockMvc.perform(get("/api/types/enum").param("role", "ADMIN"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.value").value("ADMIN"));
	}

	@Test
	void convertsListRequestParam() throws Exception {
		mockMvc.perform(get("/api/types/list").param("tags", "java,spring,api"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.value", contains("java", "spring", "api")));
	}

	@Test
	void handlesOptionalRequestParam() throws Exception {
		mockMvc.perform(get("/api/types/optional"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.value").value("not provided"));
	}

	@Test
	void handlesDefaultRequestParam() throws Exception {
		mockMvc.perform(get("/api/types/default"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.value").value(10));
	}

	@Test
	void convertsPathVariable() throws Exception {
		mockMvc.perform(get("/api/types/path/123"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.value").value(123));
	}

	@Test
	void convertsMixedRequestParams() throws Exception {
		mockMvc.perform(get("/api/types/mix")
						.param("name", "Ali")
						.param("age", "25")
						.param("active", "true")
						.param("role", "ADMIN"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.name").value("Ali"))
				.andExpect(jsonPath("$.age").value(25))
				.andExpect(jsonPath("$.active").value(true))
				.andExpect(jsonPath("$.role").value("ADMIN"));
	}

}
