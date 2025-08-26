package fr.pilou.partyapi.role;

import fr.pilou.partyapi.role.annotation.CampRegistry;
import lombok.Getter;
import org.bukkit.ChatColor;

@Getter
public abstract class Camp {
    private final String name;
    private final ChatColor color;

    public Camp(){
        CampRegistry campRegistry = getClass().getAnnotation(CampRegistry.class);
        this.name = campRegistry.name();
        this.color = campRegistry.color();
    }
}
