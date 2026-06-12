package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void testHelloEndpoint() {
		String name = "Tester";
		String response = new DemoApplication().hello(name);
		assert(response.equals("Hello Tester!"));
	}
}
