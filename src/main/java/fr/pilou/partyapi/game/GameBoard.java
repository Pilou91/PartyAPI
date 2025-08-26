package fr.pilou.partyapi.game;

import ca.kaxx.board.adapter.KaxxScoreboardAdapter;
import ca.kaxx.board.animation.ScoreboardAnimation;
import fr.pilou.partyapi.PartyAPI;
import lombok.RequiredArgsConstructor;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

import javax.annotation.Nonnull;
import java.util.Collection;
import java.util.List;

@RequiredArgsConstructor
public class GameBoard implements KaxxScoreboardAdapter {
    private final GameHandler gameHandler;
    private final GameModule gameModule;
    private final ChatColor color;

    public GameBoard(GameHandler gameHandler){
        this.gameHandler = gameHandler;
        this.gameModule = gameHandler.getGameModule();
        this.color = gameModule.getColor();
    }

    @Override
    public String getTitle(@Nonnull Player player) {
        return color + "§l" + gameModule.getName();
    }

    @Override
    public Collection<String> getLines(@Nonnull Player player) {
        GameState gameState = gameHandler.getGameState();
        ScoreboardAnimation scoreboardAnimation = PartyAPI.get().getScoreboardHandler().getScoreboardAnimation();
        if(gameState == GameState.WAITING || gameState == GameState.LAUNCHING) {
            return List.of(
                    "§1",
                    "  Joueur(s): " + color + gameHandler.getGamePlayers().values().size(),
                    "§2",
                    scoreboardAnimation.getAnimatedText()
            );
        }

        return List.of(
                "§1",
                "  Joueur(s): " + color + gameHandler.getGamePlayers().values().size(),
                "§2",
                scoreboardAnimation.getAnimatedText()
        );
    }
}
