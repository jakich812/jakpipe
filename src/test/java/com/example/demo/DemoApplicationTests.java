package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
// НУЖНО ДОБАВИТЬ ЭТУ СТРОКУ, чтобы тестовый класс увидел главный класс:
import com.example.demo.DemoApplication;

@SpringBootTest(classes = DemoApplication.class)
class DemoApplicationTests {

	@Test
	void contextLoads() {
		// ...
	}
}