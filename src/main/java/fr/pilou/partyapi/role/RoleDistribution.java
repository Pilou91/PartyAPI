package fr.pilou.partyapi.role;

import fr.pilou.partyapi.game.GameHandler;
import fr.pilou.partyapi.game.GamePlayer;
import fr.pilou.powerapi.PowerAPI;

public class RoleDistribution {
    private final GameHandler gameHandler;

    public RoleDistribution(GameHandler gameHandler) {
        this.gameHandler = gameHandler;
    }

    public void start() {
        for (GamePlayer gamePlayer : gameHandler.getGamePlayers().values()) {
            Role role = gamePlayer.getRole();
            role.onRole(gamePlayer);
            for (String line : role.getDescription()) {
                gamePlayer.sendMessage(line);
            }

            role.getPowers().forEach(power -> PowerAPI.addPower(gamePlayer.getUniqueId(), power));
        }
    }
}
