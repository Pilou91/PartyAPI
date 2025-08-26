package fr.pilou.partyapi.game;

import ca.kaxx.board.KaxxScoreboardHandler;
import ca.kaxx.board.animation.ScoreboardAnimation;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import fr.pilou.commandapi.CommandAPI;
import fr.pilou.partyapi.PartyAPI;
import fr.pilou.partyapi.commands.GameModuleCommand;
import fr.pilou.partyapi.listeners.annotation.ListenerRegistry;
import fr.pilou.partyapi.role.Camp;
import fr.pilou.partyapi.role.Role;
import fr.pilou.partyapi.role.RoleDistribution;
import fr.pilou.partyapi.role.annotation.CampRegistry;
import fr.pilou.partyapi.role.annotation.RoleRegistry;
import fr.pilou.partyapi.tasks.CountdownTask;
import fr.pilou.partyapi.tasks.LaunchGameTask;
import fr.pilou.partyapi.utils.ItemBuilder;
import fr.pilou.partyapi.utils.ReflectionUtils;
import fr.pilou.powerapi.PowerAPI;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.WorldType;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Getter
@Setter
public class GameHandler {
    @Getter
    private final Map<UUID, GamePlayer> gamePlayers;
    private GameState gameState;
    private GameModule gameModule;
    private GameWorld gameWorld;
    private final List<Class<? extends Role>> roles;
    private final List<Camp> camps;
    private final Map<Class<?>, Listener> registeredListeners;
    private boolean forceStart = false;

    public GameHandler() {
        this.gamePlayers = Maps.newHashMap();
        this.gameWorld = new GameWorld("default", WorldType.FLAT).create();
        CountdownTask countdownTask = new CountdownTask(this);

        this.roles = Lists.newArrayList();
        this.camps = Lists.newArrayList();
        this.registeredListeners = Maps.newHashMap();

        countdownTask.runTaskTimer(PartyAPI.get(), 0L, 20L);
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;

        List<Class<?>> listenerClasses = ReflectionUtils.getClassWithAnnotation(PartyAPI.get(), ListenerRegistry.class);

        for (Class<?> clazz : listenerClasses) {
            if (!Listener.class.isAssignableFrom(clazz)) continue;

            ListenerRegistry registry = clazz.getAnnotation(ListenerRegistry.class);
            List<GameState> applicableStates = Arrays.asList(registry.gameStates());

            boolean shouldBeActive = applicableStates.isEmpty() || applicableStates.contains(gameState);
            boolean isAlreadyRegistered = registeredListeners.containsKey(clazz);

            if (!shouldBeActive && isAlreadyRegistered) {
                Listener listener = registeredListeners.remove(clazz);
                HandlerList.unregisterAll(listener);
                System.out.println("(UHC API) UNREGISTER CLASS " + clazz.getSimpleName());
                continue;
            }

            if (shouldBeActive && !isAlreadyRegistered) {
                try {
                    Listener listener = (Listener) clazz.getDeclaredConstructor().newInstance();
                    Bukkit.getPluginManager().registerEvents(listener, PartyAPI.get());
                    registeredListeners.put(clazz, listener);
                    System.out.println("(UHC API) REGISTER CLASS " + clazz.getSimpleName());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

        }
    }

    public GamePlayer getGamePlayer(UUID uuid) {
        return gamePlayers.computeIfAbsent(uuid, GamePlayer::new);
    }

    public GamePlayer getGamePlayer(Player player) {
        return getGamePlayer(player.getUniqueId());
    }

    public void removeGamePlayer(UUID uuid) {
        gamePlayers.remove(uuid);
    }

    public void removeGamePlayer(Player player) {
        removeGamePlayer(player.getUniqueId());
    }

    public void setGameModule(GameModule gameModule, JavaPlugin plugin) {
        this.gameModule = gameModule;

        CommandAPI.registerMainCommands(PartyAPI.get(), new GameModuleCommand(gameModule));

        KaxxScoreboardHandler scoreboardHandler = PartyAPI.get().getScoreboardHandler();
        scoreboardHandler.setAdapter(new GameBoard(this));

        PowerAPI.init(PartyAPI.get(), gameModule.prefix());

        List<Class<?>> classWithAnnotation = ReflectionUtils.getClassWithAnnotation(plugin, RoleRegistry.class);

        for (Class<?> clazz : classWithAnnotation) {
            roles.add((Class<? extends Role>) clazz);
        }

        List<Class<?>> classWithAnnotations = ReflectionUtils.getClassWithAnnotation(plugin, CampRegistry.class);

        for (Class<?> clazz : classWithAnnotations) {
            Object object = null;
            try {
                object = clazz.getDeclaredConstructor().newInstance();
                if (!(object instanceof Camp camp)) {
                    continue;
                }

                camps.add(camp);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public void launchGame() {
        setGameState(GameState.LAUNCHING);

        LaunchGameTask launchGameTask = new LaunchGameTask(this);
        launchGameTask.runTaskTimer(PartyAPI.get(), 0L, 2L);
    }

    public void game() {
        setGameState(GameState.IN_GAME);

        for (Player player : Bukkit.getOnlinePlayers()) {
            PlayerInventory inventory = player.getInventory();

            inventory.addItem(new ItemBuilder(Material.DIAMOND_SWORD)
                    .addEnchant(Enchantment.DAMAGE_ALL, 3)
                    .setUnbreakable(true)
                    .build());

            inventory.addItem(new ItemBuilder(Material.BOW)
                    .addEnchant(Enchantment.ARROW_DAMAGE, 3)
                    .setUnbreakable(true)
                    .build());

            inventory.addItem(new ItemStack(Material.ARROW, 32));

            inventory.addItem(new ItemStack(Material.GOLDEN_APPLE, 32));

            inventory.addItem(new ItemStack(Material.COOKED_BEEF, 64));

            inventory.setHelmet(new ItemBuilder(Material.DIAMOND_HELMET)
                    .addEnchant(Enchantment.PROTECTION_ENVIRONMENTAL, 2)
                    .setUnbreakable(true)
                    .build());
            inventory.setChestplate(new ItemBuilder(Material.DIAMOND_CHESTPLATE)
                    .setUnbreakable(true)
                    .addEnchant(Enchantment.PROTECTION_ENVIRONMENTAL, 2)
                    .build());
            inventory.setBoots(new ItemBuilder(Material.DIAMOND_BOOTS)
                    .setUnbreakable(true)
                    .addEnchant(Enchantment.PROTECTION_ENVIRONMENTAL, 2)
                    .build());

            inventory.setLeggings(new ItemBuilder(Material.IRON_LEGGINGS)
                    .setUnbreakable(true)
                    .addEnchant(Enchantment.PROTECTION_ENVIRONMENTAL, 3)
                    .build());

            inventory.addItem(new ItemStack(Material.COBBLESTONE, 64));
            inventory.addItem(new ItemStack(Material.COBBLESTONE, 64));
            inventory.addItem(new ItemStack(Material.COBBLESTONE, 64));
            inventory.addItem(new ItemStack(Material.COBBLESTONE, 64));

            inventory.addItem(new ItemStack(Material.WATER_BUCKET, 2));

            inventory.addItem(new ItemStack(Material.LAVA_BUCKET, 2));
        }


        RoleDistribution roleDistribution = new RoleDistribution(this);
        roleDistribution.start();
    }
}
