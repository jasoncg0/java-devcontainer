package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.webmvc.error.ErrorController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication implements ErrorController {
  private static final String ERROR_PATH = "/error";

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	} 
  @GetMapping("/")
  public String index() {
      return String.format("Hello");
  }
    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
      return String.format("Hello %s!", name);
    }

    @RequestMapping(value = ERROR_PATH)
    public String error() {
        return "An error occurred.";
    }

}
