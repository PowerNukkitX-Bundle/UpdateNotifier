package org.powernukkitx.updatenotifier;

import org.powernukkitx.plugin.PluginBase;
import org.powernukkitx.updatenotifier.config.Configuration;
import org.powernukkitx.updatenotifier.listener.EventListener;
import org.powernukkitx.updatenotifier.tasks.UpdateCheckTask;
import lombok.Getter;

public class UpdateNotifier extends PluginBase {

    @Getter
    private static UpdateNotifier instance;
    @Getter
    private static Configuration configuration;

    @Override
    public void onEnable() {
        instance = this;
        configuration = new Configuration();

        getServer().getScheduler().scheduleAsyncTask(new UpdateCheckTask());
        getServer().getPluginManager().registerEvents(new EventListener(), this);
    }
}