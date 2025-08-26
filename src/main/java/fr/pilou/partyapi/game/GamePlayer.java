package fr.pilou.partyapi.game;

import fr.pilou.partyapi.role.Role;
import fr.pilou.potionapi.PotionAPI;
import fr.pilou.potionapi.potions.CustomPotionType;
import fr.pilou.potionapi.profile.Profile;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.PlayerInventory;

import java.util.UUID;

@Setter
@Getter
public class GamePlayer {
    private final UUID uniqueId;
    private Role role;
    private boolean noFall, safeNoFall = false;
    private boolean alive = true;

    public GamePlayer(UUID uniqueId) {
        this.uniqueId = uniqueId;
    }

    public String getName() {
        return this.isOnline() ? this.getPlayer().getName() : this.getOfflinePlayer().getName();
    }

    public Player getPlayer() {
        return Bukkit.getPlayer(this.uniqueId);
    }

    public OfflinePlayer getOfflinePlayer() {
        return Bukkit.getOfflinePlayer(this.uniqueId);
    }

    public boolean isOnline() {
        return this.getPlayer() != null;
    }

    public void addPotion(CustomPotionType type, int level){
        Profile profile = PotionAPI.getProfile(uniqueId);
        profile.addPotion(type, level);
    }

    public void addPotion(CustomPotionType type, int level, int duration){
        Profile profile = PotionAPI.getProfile(uniqueId);
        profile.addPotion(type, level, duration);
    }

    public void removePotion(CustomPotionType type){
        Profile profile = PotionAPI.getProfile(uniqueId);
        profile.removePotion(type);
    }

    public void clearInventory() {
        Player player = getPlayer();
        if (player == null) {
            return;
        }

        PlayerInventory inventory = player.getInventory();
        inventory.setHelmet(null);
        inventory.setChestplate(null);
        inventory.setLeggings(null);
        inventory.setBoots(null);
        inventory.clear();
    }

    public void sendMessage(String message) {
        Player player = getPlayer();
        if (player == null) {
            return;
        }

        player.sendMessage(message);
    }

    public void teleport(Location location) {
        Player player = getPlayer();
        if (player == null) {
            return;
        }

        player.teleport(location);
    }
}
