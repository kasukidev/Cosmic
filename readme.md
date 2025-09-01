# 🌌 Cosmic

A lightweight, optimized plugin that provides essential commands and utilities for your Minecraft server.  
Built for **performance, clarity, and customization**.

## ⚙️ Commands & Permissions

### 🛠️ Core Commands

| Command   | Aliases                       | Permission   | Description                                     |
|-----------|-------------------------------|--------------|-------------------------------------------------|
| `/fly`    | –                             | `cosmic.fly` | Toggles flight mode on/off.                     |
| `/heal`   | –                             | `cosmic.heal` | Fully restores health and extinguishes fire.    |
| `/feed`   | –                             | `cosmic.feed` | Restores hunger to full.                        |
| `/warp`   | `/warps`, `/ewarp`, `/ewarps` | `cosmic.warp` | Locations players can telepor to around the map |

---

### 📂 Subcommands

#### `/warp`

| Subcommand | Usage Example                | Permission            | Description                             |
|------------|------------------------------|-----------------------|-----------------------------------------|
| `delete`   | `/warp delete <name>`        | `cosmic.warp.delete`  | Delete a warp                           |
| `create`   | `/warp create <name>`        | `cosmic.warp.create`  | Create a warp                           |
| `setPerm`  | `/warp setperm <permission>` | `cosmic.warp.setperm` | Set a permission required to use a warp |
| `setPerm`  | `/warp toggle <name>`        | `cosmic.warp.toggle`  | Toggle the usability of a warp          |
---

### 🔑 Permission Reference

| Permission                    | Description                        |
|-------------------------------|------------------------------------|
| `cosmic.fly`                  | Allows the player to toggle flight |
| `cosmic.feed`                 | Fills a player’s hunger bar        |
| `cosmic.feed.bypass_cooldown` | Bypass the feed cooldown           |
| `cosmic.heal`                 | Fully fill a player’s health bar   |
| `cosmic.heal.bypass_cooldown` | Bypass the cooldown on /heal       |
| `cosmic.warp`                 | Base permission for warp command   |
| `cosmic.warp.delete`          | Access to `/warp delete`           |
| `cosmic.warp.create`          | Access to `/warp create`           |
| `cosmic.warp.setperm`         | Access to `/warp setperm`          |
| `cosmic.warp.toggle`          | Access to `/warp toggle`           |