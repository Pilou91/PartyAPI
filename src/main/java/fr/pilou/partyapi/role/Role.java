package fr.pilou.partyapi.role;

import com.google.common.collect.Lists;
import fr.pilou.partyapi.game.GamePlayer;
import fr.pilou.partyapi.role.annotation.RoleRegistry;
import fr.pilou.powerapi.powers.Power;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public abstract class Role {
    private final String name;
    private final List<Power> powers;

    public Role(){
        RoleRegistry roleRegistry = getClass().getAnnotation(RoleRegistry.class);
        this.name = roleRegistry.name();
        this.powers = Lists.newArrayList();
    }

    public void addPower(Power... power){
        powers.addAll(List.of(power));
    }

    public List<String> getDescription(){
        return new ArrayList<>();
    }

    public void onRole(GamePlayer gamePlayer){

    }

    public void onKill(GamePlayer killer, GamePlayer victim){

    }

    public void onDeath(GamePlayer victim, GamePlayer killer){

    }
}
