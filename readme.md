# 🌌 Cosmic

**Cosmic** is a lightweight, optimized plugin providing essential commands and utilities for your Minecraft server.  
Designed for **performance, clarity, and customization**.

---

## ⚙️ Commands & Permissions

### 🛠️ Core Commands

| Command      | Aliases                       | Permission         | Description                                      |
|--------------|-------------------------------|--------------------|--------------------------------------------------|
| `/fly`       | –                             | `cosmic.fly`       | Toggle flight mode on/off.                       |
| `/heal`      | –                             | `cosmic.heal`      | Fully restore health and extinguish fire.        |
| `/feed`      | –                             | `cosmic.feed`      | Restore hunger to full.                          |
| `/warp`      | `/warps`, `/ewarp`, `/ewarps` | `cosmic.warp`      | Teleport to predefined locations around the map. |
| `/home`      | `/homes`                      | `cosmic.home`      | Set waypoints and teleport to them.              |
| `/spawn`     | –                             | `cosmic.spawn`     | Teleport to global server spawn points.          |
| `/god`       | –                             | `cosmic.god`       | Enable 'god mode' where you take no damage       |
| `/fix`       | –                             | `cosmic.fix`       | Fix an items durability                          |
| `/near`      | –                             | `cosmic.near`      | View nearby players                              |
| `/gamemode`  | –                             | `cosmic.gamemode`  | Change a players gamemode                        |
| `/clear`     | –                             | `cosmic.clear`     | Clear your or another players inventory          |
| `/trash`     | –                             | `cosmic.trash`     | Open a disposal menu                             |
| `/craft`     | –                             | `cosmic.craft`     | Open a crafting table                            |
| `/invsee`    | –                             | `cosmic.invsee`    | View a players inventory                         |
| `/msg`       | –                             | `cosmic.msg`       | Send private messages to other players           |
| `/tpa`       | –                             | `cosmic.tpa`       | Request to teleport to a player                  |
| `/tpahere`   | –                             | `cosmic.tpahere`   | Request to teleport a player to you              |
| `/tpaccept`  | –                             | `cosmic.tpa`       | Accept a teleport request                        |
| `/block`     | –                             | `cosmic.msg`       | Block a player from messaging you                |
| `/tp`        | –                             | `cosmic.tp`        | Teleport to a player forcefully                  |
| `/tphere`    | –                             | `cosmic.tphere`    | Teleport a player to you forcefully              |
| `/tppos`     | –                             | `cosmic.tppos`     | Teleport to a specified position in your world   |
| `/item`      | –                             | `cosmic.item`      | Quickly get an item                              |
| `/reply`     | –                             | `cosmic.msg`       | Reply to the last person who sent you a msg      |
| `/smite`     | –                             | `cosmic.smite`     | Summon a lightning bolt                          |
| `/suicide`   | –                             | `cosmic.suicide`   | Kill yourself lmao                               |
| `/socialspy` | –                             | `cosmic.socialspy` | View other players messages w/o them knowing     |


---

### 📂 Subcommands

#### `/warp`

| Subcommand | Usage Example                | Permission            | Description                              |
|------------|------------------------------|-----------------------|------------------------------------------|
| `create`   | `/warp create <name>`        | `cosmic.warp.create`  | Create a new warp.                       |
| `delete`   | `/warp delete <name>`        | `cosmic.warp.delete`  | Delete an existing warp.                 |
| `setPerm`  | `/warp setperm <permission>` | `cosmic.warp.setperm` | Set a permission required to use a warp. |
| `toggle`   | `/warp toggle <name>`        | `cosmic.warp.toggle`  | Enable or disable a warp.                |
| `list`     | `/warp list`                 | `cosmic.warp.list`    | View all available warps.                |

#### `/home`

| Subcommand | Usage Example         | Permission    | Description         |
|------------|----------------------|---------------|-------------------|
| `set`      | `/home set <name>`    | `cosmic.home` | Set a new home.    |
| `delete`   | `/home delete <name>` | `cosmic.home` | Delete an existing home. |

#### `/spawn`

| Subcommand | Usage Example          | Permission          | Description                  |
|------------|-----------------------|-------------------|------------------------------|
| `set`      | `/spawn set <name>`    | `cosmic.spawn.set` | Set a spawn point for a world. |

#### `/fix`

| Subcommand | Usage Example | Permission       | Description                                                |
|------------|---------------|------------------|------------------------------------------------------------|
| `all`      | `/fix all`    | `cosmic.fix_all` | Fix all of the items/armor a player has in their inventory |

#### `/gamemode`

| Subcommand  | Usage Example  | Permission                    | Description                          |
|-------------|----------------|-------------------------------|--------------------------------------|
| `creative`  | `/gamemode c`  | `cosmic.gamemode.creative`    | Set a players gamemode to creative   |
| `survival`  | `/gamemode s`  | `cosmic.gamemode.survival`    | Set a players gamemode to survival   |
| `adventure` | `/gamemode a`  | `cosmic.gamemode.adventure`   | Set a players gamemode to adventure  |
| `spectator` | `/gamemode sp` | `cosmic.gamemode.spectator`   | Set a players gamemode to spectator  |


---

### 🔑 Permission Reference

| Permission                       | Description                              |
|----------------------------------|------------------------------------------|
| `cosmic.bypass_teleport_warmup`  | Bypass the teleport warmup feature.      |
| `cosmic.fly`                     | Access to `/fly`.                        |
| `cosmic.feed`                    | Access to `/feed`.                       |
| `cosmic.feed.bypass_cooldown`    | Bypass `/feed` cooldown.                 |
| `cosmic.heal`                    | Access to `/heal`.                       |
| `cosmic.heal.bypass_cooldown`    | Bypass `/heal` cooldown.                 |
| `cosmic.warp`                    | Access to `/warp <name>`.                |
| `cosmic.warp.create`             | Access to `/warp create`.                |
| `cosmic.warp.delete`             | Access to `/warp delete`.                |
| `cosmic.warp.setperm`            | Access to `/warp setperm`.               |
| `cosmic.warp.toggle`             | Access to `/warp toggle`.                |
| `cosmic.warp.list`               | Access to `/warp list`.                  |
| `cosmic.home`                    | Access to `/home` commands.              |
| `cosmic.spawn`                   | Access to `/spawn`.                      |
| `cosmic.spawn.set`               | Access to `/spawn set`.                  |
| `cosmic.god`                     | Access to `/god`.                        |
| `cosmic.near`                    | Access to `/near`.                       |
| `cosmic.fix`                     | Access to `/fix`.                        |
| `cosmic.fix_all`                 | Access to `/fix all`.                    |
| `cosmic.fix_all.bypass_cooldown` | Bypass `/fix all` cooldown               |
| `cosmic.gamemode`                | Access to `/gamemode`.                   |
| `cosmic.gamemode.creative`       | Access to `/gamemode c`.                 |
| `cosmic.gamemode.survival`       | Access to `/gamemode s`.                 |
| `cosmic.gamemode.adventure`      | Access to `/gamemode a`.                 |
| `cosmic.gamemode.spectator`      | Access to `/gamemode sp`.                |
| `cosmic.clear`                   | Access to `/clear`.                      |
| `cosmic.clear.others`            | Access to `/clear <player>`.             |
| `cosmic.trash`                   | Access to `/trash`.                      |
| `cosmic.craft`                   | Access to `/craft`.                      |
| `cosmic.invsee`                  | Access to `/invsee`.                     |
| `cosmic.msg`                     | Access to `/msg`, `/block`, and `/reply` |
| `cosmic.tpa`                     | Access to `/tpa` and `/tpaccept`.        |
| `cosmic.tpahere`                 | Access to `/tpahere`.                    |
| `cosmic.tp`                      | Access to `/tp`.                         |
| `cosmic.tphere`                  | Access to `/tphere`.                     |
| `cosmic.tppos`                   | Access to `/tppos`.                      |
| `cosmic.item`                    | Access to `/item`.                       |
| `cosmic.smite`                   | Access to `/smite`.                      |
| `cosmic.smite.bypass_cooldown`   | Bypass `/smite` cooldown                 |
| `cosmic.suicide`                 | Access to `/suicide`                     |
| `cosmic.socialspy`               | Access to `/socialspy`                   |
---
