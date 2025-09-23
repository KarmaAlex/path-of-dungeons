package it.univaq.pathofdungeons.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.univaq.pathofdungeons.Runner;

class RunnerTest {
	
	public Runner it;

	@BeforeEach
	public void setUp() {
		it = new Runner();
	}

	@Test
	void test() {
		assertEquals(10, it.somma(5, 5));
	}

}
