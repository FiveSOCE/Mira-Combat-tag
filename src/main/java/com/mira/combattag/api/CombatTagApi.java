package com.mira.combattag.api;

import org.bukkit.entity.Player;

import java.time.Duration;
import java.util.Optional;
import java.util.UUID;

public interface CombatTagApi {
    boolean inCombat(UUID player);
    Duration remaining(UUID player);
    Optional<UUID> opponent(UUID player);
    boolean tag(Player attacker, Player victim);
    boolean clear(UUID player);
}
