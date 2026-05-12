package pablo.playerTimeChanger.listeners;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import pablo.playerTimeChanger.PlayerTimeChanger;
import pablo.playerTimeChanger.commands.PlayerTimeMenuHolder;
import pablo.playerTimeChanger.utils.LangManager;

public class PlayerTimeMenuListener implements Listener {

    private final PlayerTimeChanger plugin;
    private final LangManager langManager;

    public PlayerTimeMenuListener(PlayerTimeChanger plugin, LangManager langManager) {
        this.plugin = plugin;
        this.langManager = langManager;
    }

    @EventHandler
    public void onClick(InventoryClickEvent event){
        if(event.getView().getTopInventory().getHolder() instanceof PlayerTimeMenuHolder){
            event.setCancelled(true);
        if(event.getWhoClicked() instanceof Player player) {
            switch (event.getSlot()) {
                case 10 ->{
                    player.setPlayerTime(1000, true);
                    player.sendMessage( langManager.get("playertime.day"));
                    player.closeInventory();
                }
                case 11 ->{
                    player.setPlayerTime(13000, true);
                    player.sendMessage(langManager.get("playertime.night"));
                    player.closeInventory();
                }

                case 12 ->{
                    player.setPlayerTime(6000, true);
                    player.sendMessage(langManager.get("playertime.noon"));
                    player.closeInventory();
                }
                case 14 ->{
                    player.setPlayerTime(18000, true);
                    player.sendMessage(langManager.get("playertime.midnight"));
                    player.closeInventory();
                }
                case 15 ->{
                    player.setPlayerTime(23000, true);
                    player.sendMessage(langManager.get("playertime.sunrise"));
                    player.closeInventory();
                }
                case 16 -> {
                    player.setPlayerTime(12000, true);
                    player.sendMessage(langManager.get("playertime.sunset"));
                    player.closeInventory();
                }
                }
            }
        }


    }
}
