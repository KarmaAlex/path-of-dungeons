package it.univaq.pathofdungeons.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.univaq.pathofdungeons.Runner;
import it.univaq.pathofdungeons.domain.dungeon.Dungeon;
import it.univaq.pathofdungeons.domain.dungeon.DungeonSizes;
import it.univaq.pathofdungeons.game.impl.DungeonServiceImpl;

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

	@Test
	void testDungeonMapRepeated(){
		final int TEST_RUNS = 100;
		long startTime = System.currentTimeMillis();
		for(int i = 0; i < TEST_RUNS; i++){
			testDungeonMapSingle();
		}
		long endTime = System.currentTimeMillis();
		System.out.println("Repeated dungeon generation test completed. Average execution time: " + ((endTime - startTime) / TEST_RUNS) + "ms");
	}

	@SuppressWarnings("all")
	void testDungeonMapSingle(){
		DungeonServiceImpl ds = new DungeonServiceImpl();
		Dungeon dungeon = ds.populateDungeon(DungeonSizes.EXTRA_LARGE.size());
	}

	
	@Test
	void testDungeonMap(){
		long startTime = System.currentTimeMillis();
		DungeonServiceImpl ds = new DungeonServiceImpl();
		Dungeon dungeon = ds.populateDungeon(DungeonSizes.LARGE.size());
		long endTime = System.currentTimeMillis();
		System.out.println(dungeon);
		System.out.println("Single dungeon generation test completed. Execution time: " + (endTime - startTime) + "ms");
		assertTrue(true);
	}

}
