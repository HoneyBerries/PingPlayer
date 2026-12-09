# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

PingPlayer is a Paper/Folia/Purpur plugin (Minecraft 26.3, Java 25) that provides `/ping`, `/ip` and `/pingplayer` commands and shows color-coded ping in the tab list. Single Gradle (Kotlin DSL) project, package `me.honeyberries.pingPlayer`. There are no tests and no linter.

## Commands

- Build: `./gradlew build` → `build/libs/pingplayer-<version>.jar`. The plugin has no runtime dependencies, so no shading is done.
- Run a local test server: `./gradlew runServer` (run-paper, Minecraft 26.3).
- Use the wrapper (`./gradlew`), not a system Gradle. Build with JDK 25.

## Architecture

- `PingPlayer` (main class) wires everything in `onEnable`: loads `PingSettings`, registers the three command executors, and starts a repeating `TabUpdateTask` every tick via `Scheduler`. `PingPlayer.getInstance()` is used as a global accessor (`getPlugin(...)`), and many classes hold it in a field.
- `Scheduler` / `Task` wrap Bukkit and Folia schedulers behind one API so the plugin runs on both. Always schedule through `Scheduler`, not `Bukkit.getScheduler()` directly. Note that the "async" helpers on Folia currently use the global region scheduler.
- `PingSettings` is a singleton that owns `config.yml`. `load()` reads values with fallbacks, sorts the four ping thresholds, then writes the normalized values back to disk (`syncConfiguration`), so user edits and comments in the config get rewritten on every load/reload. Thresholds are a sorted 4-element list (excellent, good, medium, bad) shared by tab coloring and command output.
- `TabUpdateTask` sets `playerListName` for every online player with `pingplayer.viewping`, only when `show-ping-on-tab` is true.

## Config and permissions

Adding a command or permission means editing `src/main/resources/plugin.yml` as well as the Java code. `plugin.yml` is not build-filtered; its `version` and `api-version` are hand-set and must match `plugin_version` in `gradle.properties`. Permissions are `pingplayer.ping`, `.ip`, `.settings` and `.viewping`. See README.md for the full command and permission tables.

## Releases

Pushing to `main` triggers `.github/workflows/publish.yml`. It reads `plugin_version` from `gradle.properties`, skips if a GitHub release `v<version>` already exists, and otherwise runs `./gradlew clean build`, publishes to Modrinth (project `4mxNaSgs`, slug `ping-players`) with `Kir-Antipov/mc-publish@v3` and then creates the GitHub release. Bump the version in **both** `gradle.properties` (`plugin_version`) and `plugin.yml` to release. The Modrinth step needs a `MODRINTH_TOKEN` repo secret; without it the action only warns, and the GitHub release is still created (so Modrinth gets silently skipped). Licensed GPL-3.0.
