# MiraCombatTag

Rolling PvP combat tags, command lockdown and MiraFly shutdown for the Mira ecosystem.

The sections below cover version-specific downloads, dependencies, commands, permissions and plugin features for the Mira server ecosystem.

## Downloads and compatibility

| Server target | Java | Final JAR name | Download |
| --- | --- | --- | --- |
| **Paper 1.18.2** | 17 | `MiraCombattag_1.18.2.jar` | [Download 1.18.2 JAR](https://github.com/FiveSOCE/Mira-Combat-tag/releases/download/dev-1.18.2/MiraCombattag_1.18.2.jar) |
| **Paper 1.21.11–26.2** | Java 21 baseline; Paper 26.2 may require Java 25 | Not published | [Check releases](https://github.com/FiveSOCE/Mira-Combat-tag/releases) |

Install only one versioned JAR. A successful compilation is not a guarantee of in-game feature compatibility.

[Legacy source](https://github.com/FiveSOCE/Mira-Combat-tag/tree/compat/1.18.2) · [Modern source](https://github.com/FiveSOCE/Mira-Combat-tag) · [All releases](https://github.com/FiveSOCE/Mira-Combat-tag/releases)

## Download

**Latest compatibility release: v0.1.1**

[**Download MiraCombatTag-0.1.1.jar**](https://github.com/FiveSOCE/Mira-Combat-tag/releases/download/v0.1.1/MiraCombatTag-0.1.1.jar)

[View all releases](https://github.com/FiveSOCE/Mira-Combat-tag/releases)

MiraCombatTag is the PvP combat-state authority for the Mira Paper server suite. It applies a rolling combat tag whenever one player successfully damages another player, blocks commands during that tag, disables MiraFly flight immediately and ignores combat tagging inside MiraFactions SafeZones.

## Requirements / Dependencies

- Paper 1.21.11
- Java 21
- MiraCore 0.2.0 or newer
- MiraFactions 0.2.8 or newer
- MiraFly 0.1.2+ optional/recommended

MiraFactions is required because SafeZone behavior is part of the combat-tag rules. MiraFly is optional at plugin-load level, but when installed its runtime flight state is shut down on combat entry.

## Combat Rules

When actual uncancelled PvP damage occurs:

- the damaged player is tagged
- the attacking player is tagged
- both players receive the same full combat duration
- another qualifying PvP hit refreshes both players back to the full duration
- default duration is 10 seconds

MiraCombatTag only reacts after Bukkit/Paper reports real damage. Cancelled attacks and zero-damage hits do not create combat state.

Player attribution covers direct player hits plus player-owned projectiles/throwables, TNT, area-effect clouds and tameable attacks where Bukkit can resolve the responsible player.

## SafeZones

Combat tagging is disabled when either participating player is currently inside a MiraFactions SafeZone.

The damage listener also respects already-cancelled events, so MiraFactions SafeZone damage prevention remains authoritative and cannot accidentally produce a combat tag from a blocked attack.

WarZones and normal faction/wilderness territory remain tag-enabled.

## Command Lockdown

While tagged, normal players cannot use commands.

The default `commands.allowed-while-tagged` list is empty. Every attempted command is cancelled before normal command handling and the player receives the configurable `messages.command-blocked` response, including the remaining combat seconds.

Server operators have `miracombattag.bypass.commands` by default for administration/testing. This bypass affects command blocking only; it does not prevent the player from entering combat state.

## MiraFly Integration

Entering combat immediately removes MiraFly-managed flight.

MiraCombatTag disables faction flight first through MiraFactions' registered `FactionFlightController`, then disables any remaining personal MiraFly state. This is important because directly setting Bukkit `allowFlight` to false would leave MiraFly's internal state active and allow its scheduler to restore flight.

A short maintenance check keeps tagged players grounded if another system attempts to restore MiraFly state before the combat timer expires.

Creative and Spectator flight are not treated as MiraFly flight.

## Messages

`config.yml` provides customizable text for:

- entering combat
- repeated-hit timer refreshes
- blocked command attempts
- flight removal
- leaving combat

The default refresh message is intentionally blank to avoid chat spam during rapid PvP exchanges.

Supported placeholders include `%opponent%`, `%seconds%` where relevant.

## API / Events

`CombatTagApi` is registered through Bukkit ServicesManager and MiraCore.

It exposes:

- combat-state lookup
- remaining combat duration
- latest opponent lookup
- programmatic PvP tagging with SafeZone checks
- explicit tag clearing

`CombatTagChangedEvent` fires for:

- `TAGGED`
- `REFRESHED`
- `EXPIRED`
- `CLEARED`

PvP tag applications are also recorded through MiraCore audit history.

## Configuration

Default configuration:

```yaml
tag-duration-seconds: 10

commands:
  allowed-while-tagged: []

messages:
  enter: "&cYou are now in combat with &f%opponent%&c for &f%seconds%s&c."
  refresh: ""
  command-blocked: "&cYou cannot use commands while in combat. &7%seconds%s remaining."
  fly-disabled: "&cFlight was disabled because you entered combat."
  expired: "&aYou are no longer in combat."
```


## Permissions

| Permission | Default | Description |
| --- | --- | --- |
| `miracombattag.bypass.commands` | op | Allows commands while combat tagged. |
