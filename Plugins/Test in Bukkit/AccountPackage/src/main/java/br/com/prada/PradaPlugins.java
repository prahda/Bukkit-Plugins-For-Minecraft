package br.com.prada;

import org.bukkit.plugin.java.JavaPlugin;

public class PradaPlugins extends JavaPlugin {

    @Override
    public void onEnable() {

        TagManager.registrarTag(new Tag("ADMIN", "§4§LAdmin§4"));
        TagManager.registrarTag(new Tag("MOD", "§5§LMod§5"));
        TagManager.registrarTag(new Tag("HELPER", "§b§LHelper§b"));

        getCommand("account").setExecutor(new ComandoAccount());
        getCommand("tag").setExecutor(new ComandoTag());
        getCommand("verinfo").setExecutor(new ComandoInfo());

        getServer().getPluginManager().registerEvents(new ChatListener(), this);
        getServer().getPluginManager().registerEvents(new FireworkBoostListener(), this);

        getLogger().info("PradaPlugins ligado com sucesso!");
    }
}
