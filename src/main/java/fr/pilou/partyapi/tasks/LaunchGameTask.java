package fr.pilou.partyapi.tasks;

import com.google.common.collect.Lists;
import fr.pilou.partyapi.PartyAPI;
import fr.pilou.partyapi.game.GameHandler;
import fr.pilou.partyapi.game.GamePlayer;
import fr.pilou.partyapi.role.Role;
import fr.pilou.partyapi.utils.ComponentUtils;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class LaunchGameTask extends BukkitRunnable {
    private final GameHandler gameHandler;
    private final List<GamePlayer> gamePlayers;
    private final List<Class<? extends Role>> roles;
    private final World world;

    public LaunchGameTask(GameHandler gameHandler) {
        this.gameHandler = gameHandler;
        this.gamePlayers = Lists.newArrayList(gameHandler.getGamePlayers().values());
        this.roles = Lists.newArrayList(gameHandler.getRoles());
        this.world = gameHandler.getGameWorld().getWorld();

        Collections.shuffle(gamePlayers);
        Collections.shuffle(roles);
    }

    @Override
    public void run() {
        if (gamePlayers.isEmpty() || roles.isEmpty()) {
            gameHandler.game();
            cancel();
            return;
        }

        Role role = null;

        GamePlayer gamePlayer = gamePlayers.get(0);
        Class<? extends Role> roleClass = roles.get(0);


        try {
            role = roleClass.getDeclaredConstructor().newInstance();
        } catch (Exception exception) {
            exception.printStackTrace();
        }

        if (role instanceof Listener listener) {
            Bukkit.getPluginManager().registerEvents(listener, PartyAPI.get());
        }

        gamePlayer.setRole(role);

        double x = ThreadLocalRandom.current().nextInt(-150, 150);
        double z = ThreadLocalRandom.current().nextInt(-150, 150);
        double y = world.getHighestBlockYAt((int) x, (int) z);
        Location location = new Location(world, x, y, z);
        gamePlayer.teleport(location);

        for (
                Player player : Bukkit.getOnlinePlayers()) {
            ComponentUtils.actionBar(player, "§fTéléportation de §e" + gamePlayer.getName());
            player.playSound(player.getLocation(), Sound.CHICKEN_EGG_POP, 1f, 1f);
        }

        gamePlayers.remove(gamePlayer);
        roles.remove(roleClass);
    }
}
