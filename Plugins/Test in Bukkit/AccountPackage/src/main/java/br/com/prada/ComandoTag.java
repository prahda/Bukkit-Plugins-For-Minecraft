package br.com.prada;

import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ComandoTag implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Apenas jogadores.");
            return true;
        }

        Player player = (Player) sender;

        player.sendMessage("§8Suas tags:");

        for (Tag tag : TagManager.getTodasTags()) {

            TextComponent texto = new TextComponent("-> " + tag.getFormatada());

            texto.setClickEvent(new ClickEvent(
                    ClickEvent.Action.RUN_COMMAND,
                    "/account " + player.getName() + " package tag " + tag.getNome()
            ));

            player.spigot().sendMessage(texto);
        }

        return true;
    }
}
