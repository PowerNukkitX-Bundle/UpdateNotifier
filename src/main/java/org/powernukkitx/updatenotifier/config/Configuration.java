package org.powernukkitx.updatenotifier.config;

import org.powernukkitx.updatenotifier.UpdateNotifier;
import lombok.Getter;

@Getter
public class Configuration {

    private final String repositoryUrl;
    private final String notifyMessage;
    private final boolean notifyJoin;

    public Configuration(){
        UpdateNotifier plugin = UpdateNotifier.getInstance();
        plugin.saveDefaultConfig();

        repositoryUrl = plugin.getConfig().getString("repository-url", "PowerNukkitX/PowerNukkitX");
        notifyMessage = plugin.getConfig().getString("notify.message", "§5New update is available! You can download it from: §f%repositoryUrl%");
        notifyJoin = plugin.getConfig().getBoolean("notify.join", true);
    }
}
