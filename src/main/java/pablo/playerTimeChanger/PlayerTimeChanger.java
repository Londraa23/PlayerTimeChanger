package pablo.playerTimeChanger;

import org.bukkit.plugin.java.JavaPlugin;
import pablo.playerTimeChanger.commands.PlayerTimeCommand;
import pablo.playerTimeChanger.commands.PlayerTimeMenuHolder;
import pablo.playerTimeChanger.listeners.PlayerTimeMenuListener;
import pablo.playerTimeChanger.utils.LangManager;

public final class PlayerTimeChanger extends JavaPlugin {

    private PlayerTimeMenuHolder playerTimeMenuHolder;
    private LangManager langManager;

    @Override
    public void onEnable() {
        getLogger().info("Plugin has been enabled.");

        saveDefaultConfig();

        this.langManager = new LangManager(this);
        this.playerTimeMenuHolder = new PlayerTimeMenuHolder();

        getCommand("playertime").setExecutor(new PlayerTimeCommand(this, langManager, playerTimeMenuHolder));

        getServer().getPluginManager().registerEvents(new PlayerTimeMenuListener(this, langManager), this);
    }

    @Override
    public void onDisable() {
    }
}