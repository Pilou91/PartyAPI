package fr.pilou.partyapi.listeners;

import fr.pilou.partyapi.PartyAPI;
import fr.pilou.partyapi.game.GameHandler;
import fr.pilou.partyapi.game.GamePlayer;
import fr.pilou.partyapi.game.GameState;
import fr.pilou.partyapi.listeners.annotation.ListenerRegistry;
import fr.pilou.partyapi.role.Role;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.scheduler.BukkitRunnable;

@ListenerRegistry(gameStates = {GameState.IN_GAME, GameState.END})
public class GameListener implements Listener {
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event){
        Player player = event.getPlayer();
        player.setGameMode(GameMode.SPECTATOR);
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event){
        Player victim = event.getEntity();
        event.setDeathMessage("");

        GameHandler gameHandler = PartyAPI.get().getGameHandler();
        GamePlayer gamePlayer = gameHandler.getGamePlayer(victim);
        Role role = gamePlayer.getRole();

        Bukkit.broadcastMessage("§8»§f§m--------------------------------§8«");
        Bukkit.broadcastMessage("");
        Bukkit.broadcastMessage("§c" + victim.getName() + " §rest mort ! Il était §a" + role.getName());
        Bukkit.broadcastMessage("");
        Bukkit.broadcastMessage("§8»§f§m--------------------------------§8«");

        for (Player player : Bukkit.getOnlinePlayers()) {
            player.playSound(player.getLocation(), Sound.WITHER_SPAWN, 1f, 1f);
        }

        new BukkitRunnable(){
            @Override
            public void run() {
                victim.spigot().respawn();
                victim.setGameMode(GameMode.SPECTATOR);
            }
        }.runTaskLater(PartyAPI.get(), 10L);
    }
}
