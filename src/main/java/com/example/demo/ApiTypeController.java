package com.example.demo;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/types")
public class ApiTypeController {

	@GetMapping("/string")
	public Map<String, String> stringParam(@RequestParam String name) {
		return Map.of("type", "String", "value", name);
	}

	@GetMapping("/integer")
	public Map<String, Object> integerParam(@RequestParam Integer age) {
		return Map.of("type", "Integer", "value", age);
	}

	@GetMapping("/long")
	public Map<String, Object> longParam(@RequestParam Long id) {
		return Map.of("type", "Long", "value", id);
	}

	@GetMapping("/double")
	public Map<String, Object> doubleParam(@RequestParam Double price) {
		return Map.of("type", "Double", "value", price);
	}

	@GetMapping("/boolean")
	public Map<String, Object> booleanParam(@RequestParam Boolean active) {
		return Map.of("type", "Boolean", "value", active);
	}

	@GetMapping("/date")
	public Map<String, Object> dateParam(
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
		return Map.of("type", "LocalDate", "value", date);
	}

	@GetMapping("/enum")
	public Map<String, Object> enumParam(@RequestParam UserRole role) {
		return Map.of("type", "Enum", "value", role);
	}

	@GetMapping("/list")
	public Map<String, Object> listParam(@RequestParam List<String> tags) {
		return Map.of("type", "List<String>", "value", tags);
	}

	@GetMapping("/optional")
	public Map<String, Object> optionalParam(@RequestParam Optional<String> nickname) {
		return Map.of("type", "Optional<String>", "value", nickname.orElse("not provided"));
	}

	@GetMapping("/default")
	public Map<String, Object> defaultParam(@RequestParam(defaultValue = "10") Integer limit) {
		return Map.of("type", "Integer with defaultValue", "value", limit);
	}

	@GetMapping("/path/{id}")
	public Map<String, Object> pathVariable(@PathVariable Integer id) {
		return Map.of("type", "PathVariable Integer", "value", id);
	}

	@GetMapping("/mix")
	public Map<String, Object> mixedParams(
			@RequestParam String name,
			@RequestParam Integer age,
			@RequestParam Boolean active,
			@RequestParam(defaultValue = "USER") UserRole role) {
		return Map.of(
				"name", name,
				"age", age,
				"active", active,
				"role", role);
	}

	public enum UserRole {
		USER,
		ADMIN
	}
}
