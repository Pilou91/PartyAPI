package fr.pilou.partyapi.commands;

import fr.pilou.commandapi.commands.MainCommand;
import fr.pilou.commandapi.commands.SubCommand;
import fr.pilou.partyapi.PartyAPI;
import fr.pilou.partyapi.game.GameHandler;
import fr.pilou.partyapi.game.GameModule;
import fr.pilou.potionapi.PotionAPI;
import fr.pilou.potionapi.potions.CustomPotionType;
import fr.pilou.potionapi.profile.Profile;
import org.bukkit.entity.Player;

import java.util.List;

public class GameModuleCommand extends MainCommand {
    public final GameModule gameModule;

    public GameModuleCommand(GameModule gameModule){
        this.gameModule = gameModule;
    }

    @Override
    public String getCommandName() {
        return gameModule.getName();
    }

    @Override
    public List<String> getNames() {
        return List.of(gameModule.getCommandPrefix());
    }

    @Override
    public String getLore() {
        return "";
    }

    @Override
    public List<SubCommand> getSubCommands() {
        return List.of(new SubCommand(){
            @Override
            public String getName() {
                return "forcestart";
            }

            @Override
            public String getLore() {
                return "";
            }

            @Override
            public boolean onSubCommand(Player player, Object args) {
                GameHandler gameHandler = PartyAPI.get().getGameHandler();
                gameHandler.setForceStart(true);
                return true;
            }
        }, new SubCommand() {
            @Override
            public String getName() {
                return "effects";
            }

            @Override
            public String getLore() {
                return "";
            }

            @Override
            public boolean onSubCommand(Player player, Object args) {
                Profile profile = PotionAPI.getProfile(player.getUniqueId());
                int speed = profile.getPercentage(CustomPotionType.SPEED);
                int strength = profile.getPercentage(CustomPotionType.STRENGTH);
                int resistance = profile.getPercentage(CustomPotionType.RESISTANCE);
                player.sendMessage("");
                player.sendMessage("§e»§f§m-----------------------§e«");
                player.sendMessage("");
                player.sendMessage("§f• §bVitesse: §f" + speed + "%");
                player.sendMessage("§f• §cForce: §f" + strength + "%");
                player.sendMessage("§f• §7Résistance: §f" + resistance + "%");
                player.sendMessage("");
                player.sendMessage("§e»§f§m-----------------------§e«");
                return true;
            }
        });
    }
}
