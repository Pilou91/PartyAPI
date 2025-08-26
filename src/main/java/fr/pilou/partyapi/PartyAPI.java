package fr.pilou.partyapi;

import ca.kaxx.board.KaxxScoreboardHandler;
import ca.kaxx.board.animation.ScoreboardAnimation;
import fr.pilou.commandapi.CommandAPI;
import fr.pilou.menuapi.MenuAPI;
import fr.pilou.partyapi.commands.AddEffectCommand;
import fr.pilou.partyapi.commands.RemoveEffectCommand;
import fr.pilou.partyapi.game.GameHandler;
import fr.pilou.partyapi.game.GameState;
import fr.pilou.potionapi.PotionAPI;
import lombok.Getter;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class PartyAPI extends JavaPlugin {
    public static PartyAPI instance;
    private KaxxScoreboardHandler scoreboardHandler;
    private GameHandler gameHandler;

    @Override
    public void onEnable() {
        instance = this;
        MenuAPI.init(this);
        PotionAPI.init(this);
        CommandAPI.init(this);
        CommandAPI.registerMainCommands(new AddEffectCommand(), new RemoveEffectCommand());

        gameHandler = new GameHandler();
        gameHandler.setGameState(GameState.WAITING);

        scoreboardHandler = KaxxScoreboardHandler.create(this);
        scoreboardHandler.setRefreshRate(1);
        scoreboardHandler.setScoreboardAnimation(new ScoreboardAnimation("opparty.fr", ChatColor.YELLOW, ChatColor.WHITE));
    }

    public static PartyAPI get() {
        return instance;
    }
}