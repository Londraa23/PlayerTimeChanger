package pablo.playerTimeChanger.commands;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.jetbrains.annotations.NotNull;
import pablo.playerTimeChanger.PlayerTimeChanger;
import pablo.playerTimeChanger.utils.LangManager;

import java.util.List;
import java.util.UUID;

public class PlayerTimeCommand implements CommandExecutor {

    private final PlayerTimeChanger plugin;
    private final LangManager langManager;
    private final PlayerTimeMenuHolder playerTimeMenuHolder;

    public PlayerTimeCommand(PlayerTimeChanger plugin, LangManager langManager, PlayerTimeMenuHolder playerTimeMenuHolder) {
        this.plugin = plugin;
        this.langManager = langManager;
        this.playerTimeMenuHolder = playerTimeMenuHolder;
    }

    public Inventory open(Player player) {

        String menuTitle = plugin.getConfig().getString("menu.title");
        if (menuTitle == null) menuTitle = "Invalid menu name";

        Inventory menu = Bukkit.createInventory(
                playerTimeMenuHolder,
                27,
                ChatColor.translateAlternateColorCodes('&', menuTitle)
        );

        ItemStack filler = plugin.getConfig().getItemStack("menu.filler");
        if (filler == null) filler = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);

        for (int i = 0; i < menu.getSize(); i++) {
            menu.setItem(i, filler);
        }



        menu.setItem(10, createTimeItem(
                Material.valueOf(plugin.getConfig().getString("menu.day.item").toUpperCase()),
                plugin.getConfig().getString("menu.day.name"),
                plugin.getConfig().getStringList("menu.day.lore"),
                "day"
        ));

        menu.setItem(11, createTimeItem(
                Material.valueOf(plugin.getConfig().getString("menu.night.item").toUpperCase()),
                plugin.getConfig().getString("menu.night.name"),
                plugin.getConfig().getStringList("menu.night.lore"),
                "night"
        ));

        menu.setItem(12, createTimeItem(
                Material.valueOf(plugin.getConfig().getString("menu.noon.item").toUpperCase()),
                plugin.getConfig().getString("menu.noon.name"),
                plugin.getConfig().getStringList("menu.noon.lore"),
                "noon"
        ));

        menu.setItem(14, createTimeItem(
                Material.valueOf(plugin.getConfig().getString("menu.midnight.item").toUpperCase()),
                plugin.getConfig().getString("menu.midnight.name"),
                plugin.getConfig().getStringList("menu.midnight.lore"),
                "midnight"
        ));

        menu.setItem(15, createTimeItem(
                Material.valueOf(plugin.getConfig().getString("menu.sunrise.item").toUpperCase()),
                plugin.getConfig().getString("menu.sunrise.name"),
                plugin.getConfig().getStringList("menu.sunrise.lore"),
                "sunrise"
        ));

        menu.setItem(16, createTimeItem(
                Material.valueOf(plugin.getConfig().getString("menu.sunset.item").toUpperCase()),
                plugin.getConfig().getString("menu.sunset.name"),
                plugin.getConfig().getStringList("menu.sunset.lore"),
                "sunset"
        ));

        player.openInventory(menu);
        return menu;
    }

    private ItemStack createTimeItem(Material material, String name, List<String> lore, String key) {

        ItemStack item = new ItemStack(material);
        if(item == null) item = ItemStack.of(Material.BARRIER);
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return item;

        if (material == Material.PLAYER_HEAD) {

            String value = plugin.getConfig().getString("menu." + key + ".value");

            if (value != null && !value.isEmpty()) {

                SkullMeta skullMeta = (SkullMeta) meta;

                PlayerProfile profile = Bukkit.createProfile(UUID.randomUUID(), null);
                profile.setProperty(new ProfileProperty("textures", value));

                skullMeta.setPlayerProfile(profile);
                meta = skullMeta;
            }
        }

        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', name));

        meta.setLore(lore.stream()
                .map(l -> ChatColor.translateAlternateColorCodes('&', l))
                .toList());

        item.setItemMeta(meta);
        return item;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage(langManager.get("not_player"));
            return true;
        }

        open(player);
        return true;
    }
}