# 🌌 Cosmic

A lightweight, optimized plugin that provides essential commands and utilities for your Minecraft server.  
Built for **performance, clarity, and customization**.

## ⚙️ Commands & Permissions

### 🛠️ Core Commands

| Command | Aliases                       | Permission    | Description                                      |
|---------|-------------------------------|---------------|--------------------------------------------------|
| `/fly`  | –                             | `cosmic.fly`  | Toggles flight mode on/off.                      |
| `/heal` | –                             | `cosmic.heal` | Fully restores health and extinguishes fire.     |
| `/feed` | –                             | `cosmic.feed` | Restores hunger to full.                         |
| `/warp` | `/warps`, `/ewarp`, `/ewarps` | `cosmic.warp` | Locations players can teleport to around the map |
| `/home` | `/homes`,                     | `cosmic.home` | Players can set waypoints and teleport to them   |

---

### 📂 Subcommands

#### `/warp`

| Subcommand | Usage Example                | Permission            | Description                             |
|------------|------------------------------|-----------------------|-----------------------------------------|
| `delete`   | `/warp delete <name>`        | `cosmic.warp.delete`  | Delete a warp                           |
| `create`   | `/warp create <name>`        | `cosmic.warp.create`  | Create a warp                           |
| `setPerm`  | `/warp setperm <permission>` | `cosmic.warp.setperm` | Set a permission required to use a warp |
| `toggle`   | `/warp toggle <name>`        | `cosmic.warp.toggle`  | Toggle the usability of a warp          |
| `list`     | `/warp list`                 | `cosmic.warp.list`    | View a list of every warp               |

#### `/home`

| Subcommand | Usage Example         | Permission    | Description   |
|------------|-----------------------|---------------|---------------|
| `delete`   | `/home delete <name>` | `cosmic.home` | Delete a home |
| `set`      | `/home set <name>`    | `cosmic.home` | Set a home    |


---

### 🔑 Permission Reference

| Permission                    | Description                  |
|-------------------------------|------------------------------|
| `cosmic.fly`                  | Access to `/fly`             |
| `cosmic.feed`                 | Access to `/feed`            |
| `cosmic.feed.bypass_cooldown` | Bypass the feed cooldown     |
| `cosmic.heal`                 | Access to `/heal`            |
| `cosmic.heal.bypass_cooldown` | Bypass the cooldown on /heal |
| `cosmic.warp`                 | Access to `/warp <name>`     |
| `cosmic.warp.delete`          | Access to `/warp delete`     |
| `cosmic.warp.create`          | Access to `/warp create`     |
| `cosmic.warp.setperm`         | Access to `/warp setperm`    |
| `cosmic.warp.toggle`          | Access to `/warp toggle`     |
| `cosmic.warp.list`            | Access to `/warp list`       |