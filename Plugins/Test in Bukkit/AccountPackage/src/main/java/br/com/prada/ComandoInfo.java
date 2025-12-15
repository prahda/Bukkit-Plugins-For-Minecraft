package br.com.prada;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ComandoInfo implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!sender.hasPermission("prada.info")) {
            sender.sendMessage(ChatColor.RED + "Você não tem permissão.");
            return true;
        }

        if (args.length != 1) {
            sender.sendMessage(ChatColor.RED + "Utilize: /verinfo <nick>");
            return true;
        }

        Player alvo = Bukkit.getPlayer(args[0]);

        if (alvo == null) {
            sender.sendMessage(ChatColor.RED + "Jogador não encontrado.");
            return true;
        }

        String ip = alvo.getAddress().getAddress().getHostAddress();

        sender.sendMessage("§a§2Seus dados:");
        sender.sendMessage("§eJogador: §f" + alvo.getName());
        sender.sendMessage("§eIP: §f" + ip);

        return true;
    }
}
