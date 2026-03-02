# 🔨 Custom Anvil Forge

> Advanced anvil customization for **Paper / Spigot** — control merges, raise caps, and sign forged items.

---

## 📌 Overview

**Custom Anvil Forge** upgrades the vanilla anvil with:

- 🔧 Custom **max enchantment levels**
- 🧬 Controlled **enchantment merge** behavior (with caps)
- 🏷️ Optional **forge signature** (“Forjado por …”) added to item lore
- ⚙️ Configurable interaction (custom UI on anvil click)

---

## 🖼️ Screenshots

### 1) Main / Anvil UI

![Main UI](showcase/main.png)

### 2) Enchantment merge example

![Merge Example](showcase/merge.png)

### 3) Forged lore line

![Forged Lore](showcase/forged.png)

---

## ⚙️ Configuration

`config.yml`:

```yaml
functions:
  forge-message: true
  open-on-anvil-click: true

enchantments:
  LOOT_BONUS:
    max-level: 6

messages:
  forged:
    - "&7Forjado por: %prefix% %player%"
```

---

## 🔥 Features

### `functions.forge-message`

When `true`, the plugin appends a lore line to items that are forged through the anvil.

- Message format comes from `messages.forged`
- Supports placeholders (see below)

### `functions.open-on-anvil-click`

When `true`, clicking an anvil opens/uses the plugin’s custom behavior so the merge logic is consistently applied.

When `false`, vanilla behavior is preserved (plugin won’t take over the interaction).

---

## ✨ Custom enchant caps

You can define a maximum level per enchantment:

```yaml
enchantments:
  LOOT_BONUS:
    max-level: 6
```

### How merging works (simplified)

- If two items are merged and an enchantment level would exceed the configured cap:
    - the result is **clamped** to `max-level`
- This prevents “overflow”/broken levels while still allowing higher-than-vanilla caps.

> Example: **Looting VI** (instead of vanilla III), capped at **6**.

---

## 🏷️ Forge signature (lore)

Default example output:

```
&7Forjado por: %prefix% %player%
```

### Placeholders

| Placeholder  | Meaning |
|------------|---------|
| `%player%` | Player name |
| `%prefix%` | Player prefix (requires a permissions/chat prefix provider on your server) |

---

## 📦 Installation

1. Put the plugin `.jar` into `plugins/`
2. Start the server once to generate the config
3. Edit `plugins/CustomAnvil/config.yml`
4. Restart the server (recommended)

---

## 🧪 Example

Vanilla:

- Looting III + Looting III → Looting IV (and other vanilla limits apply)

With **Custom Anvil Forge**:

- Looting III + Looting III → Looting IV
- Keep merging up to **Looting VI**
- Anything above that is capped at **VI** (per config)

---

<div align="center">

**🔨 Built for servers that want control without chaos.**

</div>
