# PingPlayer

[![build](https://github.com/HoneyBerries/PingPlayer/actions/workflows/build.yml/badge.svg)](https://github.com/HoneyBerries/PingPlayer/actions/workflows/build.yml)
[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)

A lightweight Paper plugin for Minecraft **26.3** that lets players and admins check latency and IP addresses, and shows each player's ping in the tab list.

Available on [Modrinth](https://modrinth.com/plugin/ping-players).

## Features

- **Ping command** – check your own ping or another player's with `/ping [player]`
- **IP command** – view an online player's IP address with `/ip <player>`
- **Tab list ping** – ping is shown next to each name, like `Steve [42 ms]`, with the number color-coded by quality (toggleable)
- **Configurable thresholds** – tune what counts as excellent, good, medium or bad
- **Permission based** – every feature has its own permission node
- **Folia** – declared as Folia-compatible

## Compatibility

| Requirement | Version |
|-------------|---------|
| Minecraft | 26.3 |
| Server software | Paper and forks (Folia, Purpur) |
| Java | 25 |

## Commands

| Command | Aliases | Permission | Description |
|---------|---------|------------|-------------|
| `/ping [player]` | | `pingplayer.ping` | Check your own or another player's ping |
| `/ping help` | | `pingplayer.ping` | Show ping command help |
| `/ip <player>` | `/getip`, `/ipaddress` | `pingplayer.ip` | View a player's IP address |
| `/ip help` | | `pingplayer.ip` | Show IP command help |
| `/pingplayer reload` | | `pingplayer.settings` | Reload the configuration |
| `/pingplayer help` | | `pingplayer.settings` | Show admin command help |

## Permissions

| Permission | Default | Description |
|------------|---------|-------------|
| `pingplayer.ping` | everyone | Use `/ping` |
| `pingplayer.ip` | op | Use `/ip` |
| `pingplayer.settings` | op | Use `/pingplayer` admin commands |
| `pingplayer.viewping` | everyone | Have your own ping shown next to your name in the tab list |

## Configuration

`plugins/PingPlayer/config.yml` is generated on first start. Apply changes with `/pingplayer reload`.

| Option | Default | Description |
|--------|---------|-------------|
| `show-ping-on-tab` | `true` | Show ping next to player names in the tab list |
| `ping-thresholds.excellent` | `50` | Ping (ms) below this is excellent |
| `ping-thresholds.good` | `100` | Below this is good |
| `ping-thresholds.medium` | `200` | Below this is medium (shown as "ok" in `/ping`) |
| `ping-thresholds.bad` | `300` | Below this is bad. Anything higher is terrible |

A few things worth knowing:

- The four thresholds are sorted automatically, so the order you write them in doesn't matter. Negative values are rejected and the defaults are used instead.
- Every time the config is loaded (on startup and on reload), the plugin saves it back to disk with the cleaned-up values.
- `pingplayer.viewping` is checked on the player whose name is being updated, not on whoever is looking at the tab list. Players who don't have it simply don't get a ping next to their name, for everyone.
- Setting `show-ping-on-tab` to `false` stops the updates, but names already showing a ping stay that way until those players rejoin.

Ping colors in the tab list and in `/ping` output:

| Color | Quality |
|-------|---------|
| Green | Excellent |
| Yellow | Good |
| Gold | Medium |
| Red | Bad |
| Dark red | Terrible |

## Installation

1. Download the latest jar from [Modrinth](https://modrinth.com/plugin/ping-players) or [GitHub Releases](https://github.com/HoneyBerries/PingPlayer/releases).
2. Put it in your server's `plugins` folder.
3. Start the server.
4. Edit `plugins/PingPlayer/config.yml` if you want, then run `/pingplayer reload`.

## Building from source

Requires JDK 25. The Gradle wrapper is included, so no separate Gradle install is needed.

```sh
git clone https://github.com/HoneyBerries/PingPlayer.git
cd PingPlayer
./gradlew build
```

The jar is written to `build/libs/pingplayer-<version>.jar`.

## Releases

Pushing to `main` runs the [publish workflow](.github/workflows/publish.yml). If the version in `gradle.properties` has not been released yet, it builds the plugin, publishes it to Modrinth and creates a GitHub release. Bump `plugin_version` in `gradle.properties` and the `version` in `plugin.yml` to cut a new release.

## Contributing

Issues and pull requests are welcome.

## License

PingPlayer is licensed under the [GNU General Public License v3.0](LICENSE).
