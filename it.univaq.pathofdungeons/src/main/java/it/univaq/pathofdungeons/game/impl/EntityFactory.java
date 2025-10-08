package it.univaq.pathofdungeons.game.impl;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.entity.EntityStats;
import it.univaq.pathofdungeons.domain.entity.enemies.Enemy;
import it.univaq.pathofdungeons.domain.entity.enemies.EnemyTypes;
import it.univaq.pathofdungeons.domain.entity.player.Player;
import it.univaq.pathofdungeons.domain.entity.player.PlayerClasses;
import it.univaq.pathofdungeons.game.EntityStatsNotFoundException;

public class EntityFactory {
    private static final String EXT = ".properties";
    private static final String PLAYER_BASE = "config/player/";
    private static final String ENEMY_BASE = "config/enemy/";

    public static Player getPlayer(PlayerClasses pClass) throws EntityStatsNotFoundException{
        Player player = new Player(EntityServiceFactory.getService(Player.class), pClass);
        getStats(player, pClass.toString(), PLAYER_BASE);
        return player;
    }

    public static Enemy getEnemy(EnemyTypes type) throws EntityStatsNotFoundException{
        Enemy enemy = new Enemy(EntityServiceFactory.getService(Enemy.class), type);
        getStats(enemy, type.toString(), ENEMY_BASE);
        return enemy;
    }

    private static void getStats(Entity ent, String type, String base) throws EntityStatsNotFoundException{
        Properties prop = new Properties();
        try(InputStream stream = Thread.currentThread().getContextClassLoader().getResourceAsStream(base + type.toLowerCase() + EXT)){
            prop.load(stream);
            for(EntityStats stat: EntityStats.values()){
                if(stat == EntityStats.HEALTH) ent.updateStat(EntityStats.HEALTH, ent.getStat(EntityStats.MAXHEALTH));
                else if(stat == EntityStats.MANA) ent.updateStat(EntityStats.MANA, ent.getStat(EntityStats.MAXMANA));
                else ent.updateStat(stat, Integer.parseInt(prop.getProperty(stat.toString())));
            }
        } catch(IOException e){
            throw new EntityStatsNotFoundException("Errore nella lettura del file per l'entità " + type);
        } catch(NullPointerException e){
            throw new EntityStatsNotFoundException("Statistiche per l'entità " + type + " non trovate");
        }
    }
}
