package com.gmail.necnionch.myplugin.serverswitchedevent.bukkit;

import com.gmail.necnionch.myplugin.serverswitchedevent.bukkit.event.PlayerServerSwitchedEvent;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.messaging.PluginMessageListener;
import org.jetbrains.annotations.NotNull;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.UUID;

public final class ServerSwitchedEventPlugin extends JavaPlugin implements PluginMessageListener {

    public static final String CHANNEL = "serverswievt:m";

    @Override
    public void onEnable() {
        getServer().getMessenger().registerIncomingPluginChannel(this, CHANNEL, this);
    }

    @Override
    public void onDisable() {
        getServer().getMessenger().unregisterIncomingPluginChannel(this, CHANNEL, this);
    }

    @Override
    public void onPluginMessageReceived(@NotNull String channel, @NotNull Player carrier, byte[] message) {
        if (!CHANNEL.equals(channel)) return;

        try (DataInputStream in = new DataInputStream(new ByteArrayInputStream(message))) {
            UUID playerId = UUID.fromString(in.readUTF());
            String fromServer = in.readUTF();
            String toServer = in.readUTF();

            Player player = getServer().getPlayer(playerId);
            if (player == null) return;

            getServer().getPluginManager().callEvent(new PlayerServerSwitchedEvent(player, fromServer, toServer));

        } catch (IOException | IllegalArgumentException e) {
            getLogger().warning("Invalid server switch notification: " + e.getMessage());
        }
    }

}
