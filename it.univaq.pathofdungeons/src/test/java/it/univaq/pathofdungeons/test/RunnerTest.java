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

	boolean dungeonTest(){
		
		return true;
	}

	@Test
	void testDungeonMap(){
		DungeonServiceImpl ds = new DungeonServiceImpl();
		Dungeon dungeon = ds.populateDungeon(DungeonSizes.SMALL.size());
		System.out.println(dungeon);
		assertTrue(true);
	}

}
