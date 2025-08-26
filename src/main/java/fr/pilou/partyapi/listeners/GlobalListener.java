package fr.pilou.partyapi.listeners;

import fr.pilou.partyapi.PartyAPI;
import fr.pilou.partyapi.game.GameHandler;
import fr.pilou.partyapi.game.GamePlayer;
import fr.pilou.partyapi.listeners.annotation.ListenerRegistry;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerAchievementAwardedEvent;
import org.bukkit.event.weather.WeatherChangeEvent;

@ListenerRegistry()
public class GlobalListener implements Listener {
    @EventHandler
    public void onPlayerAchievementAwarded(PlayerAchievementAwardedEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onWeatherChange(WeatherChangeEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onFallDamage(EntityDamageEvent event) {
        if(!(event.getCause() == EntityDamageEvent.DamageCause.FALL)){
            return;
        }

        if (!(event.getEntity() instanceof Player victim)) {
            return;
        }

        GameHandler gameHandler = PartyAPI.get().getGameHandler();
        GamePlayer gamePlayer = gameHandler.getGamePlayer(victim);

        if (gamePlayer.isNoFall()) {
            event.setCancelled(true);
            return;
        }

        if (!gamePlayer.isSafeNoFall()) {
            return;
        }

        gamePlayer.setSafeNoFall(false);
        event.setCancelled(true);
    }
}
