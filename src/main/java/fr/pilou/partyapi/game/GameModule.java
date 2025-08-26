package fr.pilou.partyapi.game;

import com.google.common.collect.Lists;
import fr.pilou.partyapi.role.Role;
import lombok.Getter;
import org.bukkit.ChatColor;
import org.bukkit.Location;

import java.util.List;

@Getter
public abstract class GameModule {
    private final String name;
    private final ChatColor color;

    public GameModule(String name, ChatColor color) {
        this.name = name;
        this.color = color;
    }

    public String getChatPrefix(){
        return "";
    }

    public String getCommandPrefix(){
        return "";
    }

    public Location getLobbyLocation() {
        return null;
    }

    public String prefix(){
        return color + "§l" + getChatPrefix() + " §8» §r";
    }
}
