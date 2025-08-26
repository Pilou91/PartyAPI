package fr.pilou.partyapi.game;

import lombok.Getter;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.WorldType;


@Getter
public class GameWorld {
    private final String name;
    private final WorldType worldType;
    private World world;

    public GameWorld(String name, WorldType worldType){
        this.name = name;
        this.worldType = worldType;
    }

    public GameWorld create(){
        World world = WorldCreator.name(name).createWorld();
        world.setTime(0);
        world.setThunderDuration(0);
        world.setGameRuleValue("doDaylightCycle", "false");
        world.setGameRuleValue("naturalRegeneration", "false");
        world.setGameRuleValue("keepInventory", "true");
        this.world = world;
        return this;
    }
}
