package com.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.demo.entity.Student;
import com.demo.repository.StudentRepository;

@SpringBootTest
class DemoappApplicationTests {

	@Autowired
	private StudentRepository studentRepo;
	
	@Test
	void saveStudent() {
		Student s = new Student();
		s.setName("sam");
		s.setCity("bangalore");
		s.setFee(10000);
		s.setEmail("sam@gmail.com");
		
		studentRepo.save(s);
		
		
	}
}
