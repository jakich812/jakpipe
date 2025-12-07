// TodoApplication.java
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@SpringBootApplication
public class DemoApplication { // <-- ОЧЕНЬ ВАЖНО, ЧТОБЫ ЭТО БЫЛО PUBLIC
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
}

// REST Controller для проверки (в том же файле или отдельном)
@RestController
class TaskController {
	@GetMapping("/tasks")
	public List<Map<String, Object>> getTasks() {
		return List.of(
				Map.of("id", 1, "description", "Изучить Docker", "completed", true)
		);
	}
}