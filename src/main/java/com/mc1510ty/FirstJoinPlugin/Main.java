package com.mc1510ty.FirstJoinPlugin;

import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;

public class Main extends JavaPlugin implements Listener {

    private FileConfiguration config;

    @Override
    public void onLoad() {

        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, commands -> commands.registrar().register(
                Commands.literal("firstjoinplugin")
                        .then(Commands.literal("reload").executes(context -> {
                            reloadConfig();
                            String lang = config.getString("language");
                            if (lang == null || (!lang.equals("ja") && !lang.equals("en"))) {
                                getLogger().warning("Invalid configuration, falling back to default.");
                                config.set("language","en");
                                saveConfig();
                                reloadConfig();
                            }
                            String message = switch (Objects.requireNonNull(lang)) {
                                case "en" -> "Reloaded Config!";
                                case "ja" -> "設定が再読み込みされました!";
                                default -> "";
                            };
                            Component messagec = Component.text(message);
                            Bukkit.getServer().sendMessage(messagec);
                            return 1;
                        }))
                        .build()
        ));
    }

    @Override
    public void onEnable() {

        saveDefaultConfig();
        reloadConfig();
        config = getConfig();

        String lang = config.getString("language");
        if (lang == null || (!lang.equals("ja") && !lang.equals("en"))) {
            getLogger().warning("Invalid configuration, falling back to default.");
            config.set("language","en");
            saveConfig();
            reloadConfig();
        }

        Bukkit.getPluginManager().registerEvents(this, this);

        getLogger().info("FirstJoinPlugin Enabled");
    }

    @Override
    public void onDisable() {
        saveConfig();
        getLogger().info("FirstJoinPlugin Disable");
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {

        Player p = event.getPlayer();

        if (!p.hasPlayedBefore()) {

            String lang = config.getString("language", "en");
            String message = switch (lang) {
                case "en" -> "joined the world for the first time!";
                case "ja" -> "さんはワールドに初参加です";
                default -> "";
            };


            Component componentMsg = Component.text()
                    .append(Component.text("[FirstJoinPlugin] ").color((NamedTextColor.BLUE)))
                    .append(Component.text(p.getName()).color(NamedTextColor.AQUA))
                    .append(Component.text(message).color(NamedTextColor.GREEN))
                    .build();

            event.getPlayer().getScheduler().execute(this, () -> {
                Bukkit.getServer().sendMessage(componentMsg);
            },null, 1);
        }
    }


}
