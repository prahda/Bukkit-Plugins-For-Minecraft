package br.com.prada;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.scoreboard.Team;

public class ChatListener implements Listener {

    @EventHandler
    public void aoFalar(AsyncPlayerChatEvent event) {

        Player player = event.getPlayer();

        Team team = player.getScoreboard().getEntryTeam(player.getName());

        String tag = "";

        if (team != null && team.getPrefix() != null) {
            tag = team.getPrefix();
        }

        // Formato do chat
        event.setFormat(tag + ChatColor.DARK_GRAY + player.getName() + ChatColor.GRAY + ": " + ChatColor.WHITE + event.getMessage());
    }
}
