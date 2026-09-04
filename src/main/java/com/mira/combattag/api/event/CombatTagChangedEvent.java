package com.mira.combattag.api.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public final class CombatTagChangedEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();

    public enum Change {
        TAGGED,
        REFRESHED,
        EXPIRED,
        CLEARED
    }

    private final Player player;
    private final UUID playerId;
    private final UUID opponentId;
    private final Change change;
    private final long expiresAtMillis;

    public CombatTagChangedEvent(@Nullable Player player,
                                 @NotNull UUID playerId,
                                 @Nullable UUID opponentId,
                                 @NotNull Change change,
                                 long expiresAtMillis) {
        this.player = player;
        this.playerId = playerId;
        this.opponentId = opponentId;
        this.change = change;
        this.expiresAtMillis = expiresAtMillis;
    }

    public @Nullable Player player() { return player; }
    public @NotNull UUID playerId() { return playerId; }
    public @Nullable UUID opponentId() { return opponentId; }
    public @NotNull Change change() { return change; }
    public long expiresAtMillis() { return expiresAtMillis; }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static @NotNull HandlerList getHandlerList() {
        return HANDLERS;
    }
}
