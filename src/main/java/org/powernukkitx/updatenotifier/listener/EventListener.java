package org.powernukkitx.updatenotifier.listener;

import cn.nukkit.Player;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.Listener;
import cn.nukkit.event.player.PlayerJoinEvent;
import org.powernukkitx.updatenotifier.UpdateNotifier;
import org.powernukkitx.updatenotifier.config.Configuration;

public class EventListener implements Listener {

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        Configuration configuration = UpdateNotifier.getConfiguration();
        if (configuration.isNotifyJoin() && player.hasPermission("updatenotifier.notify")){
            player.sendMessage(configuration.getNotifyMessage().replace("%repositoryUrl%", "https://github.com/"+configuration.getRepositoryUrl()+"/releases"));
        }
    }
}
