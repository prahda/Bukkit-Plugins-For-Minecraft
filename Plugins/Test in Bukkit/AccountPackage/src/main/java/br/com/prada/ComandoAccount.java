package br.com.prada;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public class ComandoAccount implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!sender.hasPermission("prada.admin")) {
            sender.sendMessage(ChatColor.RED + "Sem permissão.");
            return true;
        }

        if (args.length < 4) {
            sender.sendMessage(ChatColor.RED + "Uso: /account <nick> package tag <TAG>");
            return true;
        }

        Player alvo = Bukkit.getPlayer(args[0]);
        if (alvo == null) {
            sender.sendMessage(ChatColor.RED + "Jogador offline.");
            return true;
        }

        if (!args[1].equalsIgnoreCase("package") || !args[2].equalsIgnoreCase("tag")) {
            sender.sendMessage(ChatColor.RED + "Uso correto: /account <nick> package tag <TAG>");
            return true;
        }

        Tag tag = TagManager.getTag(args[3]);
        if (tag == null) {
            sender.sendMessage(ChatColor.RED + "Tag nao encontrada.");
            return true;
        }

        aplicarTag(alvo, tag.getFormatada());

        sender.sendMessage(ChatColor.GREEN + "Tag " + tag.getNome() + " aplicada em " + alvo.getName());
        return true;
    }

    private void aplicarTag(Player player, String prefixo) {

        Scoreboard sb = Bukkit.getScoreboardManager().getMainScoreboard();
        String nomeTime = "tag_" + ChatColor.stripColor(prefixo);

        if (nomeTime.length() > 16) {
            nomeTime = nomeTime.substring(0, 16);
        }

        Team team = sb.getTeam(nomeTime);
        if (team == null) {
            team = sb.registerNewTeam(nomeTime);
        }

        team.setPrefix(prefixo + " ");
        team.addEntry(player.getName());
        player.setScoreboard(sb);
    }
}
