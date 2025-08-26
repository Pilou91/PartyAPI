package fr.pilou.partyapi.tasks;

import fr.pilou.partyapi.game.GameHandler;
import fr.pilou.partyapi.utils.ComponentUtils;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

@RequiredArgsConstructor
public class CountdownTask extends BukkitRunnable {
    private final GameHandler gameHandler;
    private int maxTimeLeft = 30;
    private int countdown = maxTimeLeft;
    private int playerSize = 1;
    private boolean status = false;
    private boolean forced = false;

    @Override
    public void run() {
        if(status && gameHandler.getGamePlayers().size() < playerSize){
            for (Player player : Bukkit.getOnlinePlayers()) {
                ComponentUtils.title(player, "§cLancement", "Arrêter", 20, 20, 20);
                player.playSound(player.getLocation(), Sound.ANVIL_USE, 1f, 1f);
            }

            countdown = maxTimeLeft;
            status = false;
        }

        if(gameHandler.getGamePlayers().size() < playerSize && !status){
            return;
        }

        status = true;

        if(countdown == 0){
            gameHandler.launchGame();
            cancel();
            return;
        }

        if(countdown > 5 && gameHandler.isForceStart() && !forced){
            countdown = 5;
            forced = true;
        }

        if(countdown <= 5 || countdown % 10 == 0){
            broadcastTime(countdown);
        }

        countdown--;
    }

    public void broadcastTime(int time){
        String prefix = gameHandler.getGameModule().prefix();

        for (Player player : Bukkit.getOnlinePlayers()) {
            ComponentUtils.title(player, "§a" + time, "", 20, 20, 20);
            player.sendMessage(prefix + "Lancement de la §epartie §rdans §a" + time + " §rseconde" + (countdown > 1 ? "s" : "") + ".");
            player.playSound(player.getLocation(), Sound.NOTE_PLING, 1f, 1f);
        }
    }
}
