# Veiled Assassin - Minecraft Plugin

Veiled Assassin is a Minecraft plugin that tracks kills made by players with the Invisibility potion effect and broadcasts a notification when an invisible player kills another player.

## Install

1. Download or build the plugin JAR.
2. Stop your Bukkit- or Paper-compatible Minecraft server.
3. Place the JAR file in the server's `plugins` folder.
4. Start or restart the server.
5. Confirm that the plugin loads successfully in the server log.

## Use

1. Join the server as a player.
2. Run `/trackinvis` to enable invisible-kill tracking.
3. When an invisible player kills another player, the server broadcasts a red message identifying the killer and victim.
4. Run `/trackinvis` again to disable tracking.

The tracking state is global for the server and is toggled by any player who runs the command. The plugin detects the standard Minecraft Invisibility potion effect on the killer at the time of the kill.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/16a96d87-4b93-48a1-b704-04e49aef4be9?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=16a96d87-4b93-48a1-b704-04e49aef4be9
