package com.gmail.necnionch.myplugin.serverswitchedevent.bungee;

import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.event.ServerSwitchEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.event.EventHandler;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public final class ServerSwitchedEventPlugin extends Plugin implements Listener {

    public static final String CHANNEL = "serverswievt:m";

    @Override
    public void onEnable() {
        getProxy().getPluginManager().registerListener(this, this);
    }

    @EventHandler
    public void onServerSwitch(ServerSwitchEvent event) {
        if (event.getFrom() == null) return;

        ServerInfo target = event.getPlayer().getServer().getInfo();

        getProxy().getScheduler().schedule(this, () -> {
            try {
                ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                DataOutputStream out = new DataOutputStream(bytes);

                out.writeUTF(event.getPlayer().getUniqueId().toString());
                out.writeUTF(event.getFrom().getName());
                out.writeUTF(target.getName());

                target.sendData(CHANNEL, bytes.toByteArray());

            } catch (IOException e) {
                getLogger().severe("Failed to send server switch notification: " + e.getMessage());
            }
        }, 500, TimeUnit.MILLISECONDS);
    }
}
