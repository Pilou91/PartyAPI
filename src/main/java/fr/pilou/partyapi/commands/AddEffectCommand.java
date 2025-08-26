package fr.pilou.partyapi.commands;

import fr.pilou.commandapi.commands.MainCommand;
import fr.pilou.partyapi.PartyAPI;
import fr.pilou.partyapi.game.GameHandler;
import fr.pilou.partyapi.game.GamePlayer;
import fr.pilou.potionapi.potions.CustomPotionType;
import org.bukkit.entity.Player;

import java.util.List;

public class AddEffectCommand extends MainCommand {

    @Override
    public String getCommandName() {
        return "Ajouter un effet";
    }

    @Override
    public List<String> getNames() {
        return List.of("addeffect");
    }

    @Override
    public String getLore() {
        return "";
    }

    @Override
    public void onMainCommand(Player player, String[] args) {
        String effectName = args[0];
        for (CustomPotionType value : CustomPotionType.values()) {
            if(value.getName().equalsIgnoreCase(effectName)){
                GameHandler gameHandler = PartyAPI.get().getGameHandler();
                GamePlayer gamePlayer = gameHandler.getGamePlayer(player.getUniqueId());
                gamePlayer.addPotion(value, Integer.parseInt(args[1]));
                return;
            }
        }
    }
}
