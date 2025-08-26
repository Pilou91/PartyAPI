package fr.pilou.partyapi.role.annotation;

import fr.pilou.partyapi.role.Camp;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface RoleRegistry {
    String name();

    Class<? extends Camp> campClass();
}
