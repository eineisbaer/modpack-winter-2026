# Modpack Winter 2026 (packwiz)

Minecraft 26.3, Fabric 0.20.1. Dieses Repo ist die Quelle für Server und Client.

- `mods/*.pw.toml`: eine Mod pro Datei, mit fester Version, Download-Link und `side` (`both`, `client` oder `server`).
- `mods/*.jar`: Jars ohne Download-Quelle (gepatchtes Geophilic und Dungeons and Taverns).
- `config/`: Configs, die auf Server und Client gleich sein müssen.

Nicht im Repo, weil je Rechner verschieden: `DistantHorizons.toml`, `c2me.toml`, `jade/sort-order.json`, `resourceful-config-web.json`, `seedgen.json`, `sereneseasons/seasons.toml`, `spark/`, `xaero/` (Ausnahme: `xaero/minimap/default_radar_categories_client.json`, siehe unten).

## Ablauf

```sh
~/go/bin/packwiz modrinth add <slug>   # Mod hinzufügen, danach side prüfen
~/go/bin/packwiz remove <name>         # Mod entfernen
~/go/bin/packwiz refresh               # nach Änderungen an config/
git commit -am "Was geändert wurde"
git push
```

Mehr in der Instanz-Doku: `MODPACK WINTER 2026 TEST/minecraft/docs/`.
