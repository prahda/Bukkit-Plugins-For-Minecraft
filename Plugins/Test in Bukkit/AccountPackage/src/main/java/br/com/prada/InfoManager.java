package br.com.prada;


import org.bukkit.Bukkit;
import org.bukkit.entity.Player;


public class InfoManager {


    public static String getIP(Player player) {
        return player.getAddress() != null ? player.getAddress().getAddress().getHostAddress() : "Desconhecido";
    }


    public static String getCidade(String ip) {
        return "Indefinida";
    }


    public static void enviarInformacoes(Player admin, Player alvo) {
        String ip = getIP(alvo);
        String cidade = getCidade(ip);


        admin.sendMessage("§aInformações do jogador: " + alvo.getName());
        admin.sendMessage("§eIP: §f" + ip);
        admin.sendMessage("§eLocalização: §f" + cidade);
    }
}