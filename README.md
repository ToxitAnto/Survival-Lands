# 🌍 SurvivalLands

> Advanced chunk-based land claiming system for Minecraft Survival servers.

---

## ✨ Features

- **Chunk claiming** — Claim individual chunks to protect your territory
- **Trust system** — Allow specific players to build and interact in your land
- **Ban system** — Block unwanted players from entering your land
- **PvP toggle** — Enable or disable PvP within your land
- **Fly toggle** — Allow flight for you and trusted players inside your land
- **Land spawn** — Set a teleport point for your land
- **Chunk map** — Visual ASCII map showing nearby claimed chunks
- **Border particles** — Particle effects when crossing land borders
- **Top leaderboard** — See who owns the most chunks
- **Admin tools** — Full admin command suite with bypass mode
- **Persistent storage** — All data saved to `lands.yml`
- **Full Tab Completion** — On all commands and subcommands

---

## 📦 Installation

1. Download the latest `.jar` from [Releases](../../releases)
2. Drop it into your server's `plugins/` folder
3. Restart the server
4. Configure `plugins/SurvivalLands/config.yml` to your liking

---

## 🔧 Requirements

| Component | Version         |
|-----------|-----------------|
| Java      | 17+             |
| Spigot/Paper | 1.20.x+      |

---

## 🎮 Commands

### Player Commands — `/land`

| Subcommand              | Description                              |
|-------------------------|------------------------------------------|
| `claim`                 | Claim the chunk you're standing in       |
| `unclaim`               | Unclaim the chunk you're standing in     |
| `info [player]`         | Show info about a land                   |
| `list`                  | Show your land summary                   |
| `map`                   | Show a map of nearby chunks              |
| `trust <player>`        | Add a player to your land whitelist      |
| `untrust <player>`      | Remove a player from your whitelist      |
| `ban <player>`          | Ban a player from your land              |
| `unban <player>`        | Unban a player from your land            |
| `pvp`                   | Toggle PvP inside your land              |
| `fly`                   | Toggle fly inside your land              |
| `name <name>`           | Set the name of your land                |
| `setspawn`              | Set your land's spawn point              |
| `spawn [player]`        | Teleport to a land's spawn               |
| `top`                   | Show top lands by chunk count            |

### Admin Commands — `/landadmin`

| Subcommand          | Description                              |
|---------------------|------------------------------------------|
| `delete <player>`   | Delete a player's entire land            |
| `bypass`            | Toggle bypass mode (ignore protections)  |
| `reload`            | Reload the configuration                 |
| `info <player>`     | Show detailed admin info about a land    |

---

## 🔑 Permissions

| Permission                     | Default | Description                          |
|-------------------------------|---------|--------------------------------------|
| `survivallands.land`          | true    | Access to `/land` commands           |
| `survivallands.landadmin`     | op      | Access to `/landadmin` commands      |
| `survivallands.bypass`        | op      | Bypass land protections              |
| `survivallands.land.fly`      | true    | Fly inside owned lands               |
| `survivallands.land.unlimited`| op      | Claim unlimited chunks               |

---

## ⚙️ Configuration

```yaml
settings:
  max-claims-per-player: 10
  fly-in-own-land: true
  show-border-particles: true
  border-particle: VILLAGER_HAPPY
```

All messages in `config.yml` are fully customizable with color codes (`&`).

---

## 🗂️ Project Structure

```
SurvivalLands/
├── src/main/java/me/ckanto/survivallands/
│   ├── SurvivalLands.java          # Main plugin class
│   ├── commands/
│   │   ├── LandCommand.java        # /land command handler
│   │   └── LandAdminCommand.java   # /landadmin command handler
│   ├── listeners/
│   │   ├── ProtectionListener.java # Block/interact/move events
│   │   └── PlayerListener.java     # Join/quit events
│   ├── managers/
│   │   ├── LandManager.java        # Core land logic & persistence
│   │   ├── BypassManager.java      # Admin bypass tracking
│   │   └── FlyManager.java         # Land fly tracking
│   ├── models/
│   │   └── Land.java               # Land data model
│   └── utils/
│       ├── MessageManager.java     # Message formatting
│       └── ChunkBorderUtil.java    # Particles & chunk map
└── src/main/resources/
    ├── plugin.yml
    └── config.yml
```

---

## 🏗️ Building

```bash
mvn clean package
```

Output JAR will be in `target/SurvivalLands-1.0.0.jar`.

---

## 📄 License

MIT License — free to use, modify, and distribute.
