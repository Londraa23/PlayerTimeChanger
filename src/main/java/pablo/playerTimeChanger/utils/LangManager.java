package pablo.playerTimeChanger.utils;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

public class LangManager {

    private final JavaPlugin plugin;
    private FileConfiguration langConfig;
    private File langFile;

    public LangManager(JavaPlugin plugin) {
        this.plugin = plugin;
        loadLangConfig();
    }

    private void loadLangConfig() {
        langFile = new File(plugin.getDataFolder(), "lang.yml");

        if (!langFile.exists()) {
            plugin.saveResource("lang.yml", false);
        }

        langConfig = YamlConfiguration.loadConfiguration(langFile);
    }

    public String get(String path) {
        String message = langConfig.getString(path, "");
        String prefix = langConfig.getString("lang.prefix", "");

        if (message.isEmpty()) {
            return prefix + "Mensaje no encontrado: " + path;
        }

        return prefix + message.replace("&", "§");
    }

    public String get(String path, Object... replacements) {
        String message = get(path);

        for (int i = 0; i < replacements.length; i += 2) {
            if (i + 1 < replacements.length) {
                String placeholder = "{" + replacements[i] + "}";
                String replacement = String.valueOf(replacements[i + 1]);
                message = message.replace(placeholder, replacement);
            }
        }

        return message;
    }

    public String getPrefix() {
        return langConfig.getString("lang.prefix", "").replace("&", "§");
    }

    public void reload() {
        langConfig = YamlConfiguration.loadConfiguration(langFile);
    }
}