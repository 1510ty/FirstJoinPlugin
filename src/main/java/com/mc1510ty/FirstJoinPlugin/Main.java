package com.mc1510ty.FirstJoinPlugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this,this);
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {

        Player p = event.getPlayer();

        if (!p.hasPlayedBefore()) {
            Bukkit.getServer().broadcast(Component.text(p.getName(), NamedTextColor.AQUA)
                    .append(Component.text("さんはワールド初参加です", NamedTextColor.GREEN)
            ));
        }

    }
}
