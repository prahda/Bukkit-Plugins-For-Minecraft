package br.com.prada;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

public class FireworkBoostListener implements Listener {

    @EventHandler
    public void aoUsarFogoDeArtificio(PlayerInteractEvent event) {

        Action action = event.getAction();

        if (action != Action.RIGHT_CLICK_AIR &&
                action != Action.RIGHT_CLICK_BLOCK &&
                action != Action.LEFT_CLICK_AIR &&
                action != Action.LEFT_CLICK_BLOCK) {
            return;
        }

        Player player = event.getPlayer();
        ItemStack item = player.getItemInHand();

        if (item == null || item.getType() != Material.FIREWORK) {
            return;
        }

        event.setCancelled(true);

        Vector impulso;

        if (player.isSneaking()) {
            impulso = player.getLocation().getDirection().multiply(1.8);
            impulso.setY(0.3);
        } else {
            impulso = new Vector(0, 1.2, 0);
        }

        player.setVelocity(impulso);
    }
}
