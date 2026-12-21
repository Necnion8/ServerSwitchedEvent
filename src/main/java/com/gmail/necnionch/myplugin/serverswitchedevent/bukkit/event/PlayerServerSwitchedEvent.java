package com.gmail.necnionch.myplugin.serverswitchedevent.bukkit.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

@SuppressWarnings("unused")
public class PlayerServerSwitchedEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final String fromServer;
    private final String toServer;

    public PlayerServerSwitchedEvent(Player player, String fromServer, String toServer) {
        this.player = player;
        this.fromServer = fromServer;
        this.toServer = toServer;
    }

    public Player getPlayer() {
        return player;
    }

    public String getFromServer() {
        return fromServer;
    }

    public String getToServer() {
        return toServer;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

}
