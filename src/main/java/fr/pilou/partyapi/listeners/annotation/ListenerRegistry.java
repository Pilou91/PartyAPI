package fr.pilou.partyapi.listeners.annotation;

import fr.pilou.partyapi.game.GameState;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface ListenerRegistry {
    GameState[] gameStates() default {};
}
