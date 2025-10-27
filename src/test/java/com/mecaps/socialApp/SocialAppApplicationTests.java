package com.mecaps.socialApp;

import com.mecaps.socialApp.Entity.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SocialAppApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	public void simpleTest(){
		assertEquals(5,2+3);
		assertTrue(5>2);
		assertFalse(0>0);
		assertNotNull(5);
	}

}
