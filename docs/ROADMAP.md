# Roadmap

## Abgeschlossene Vorarbeit

- Repository geprüft;
- zuverlässiges Fabric-26.2-Grundprojekt mit Java 25 aufgebaut;
- tatsächliche Minecraft-26.2- und Fabric-APIs für Worldgen untersucht;
- Worldgen-Architektur und Strategien für alle acht Strukturen dokumentiert.

## Aktueller Hauptmeilenstein

Ein kompilierendes Fabric-26.2-Projekt, in dem `megastructures:abandoned_factory` über eine wiederverwendbare, datengetriebene Grundlage lokalisiert und zuverlässig generiert werden kann.

## Verbindliche Reihenfolge

### 1. Technische Worldgen-Grundlage

- Datagen explizit konfigurieren;
- Resource Keys nur für tatsächlich in Java oder Datagen benötigte Inhalte anlegen;
- Verzeichnis- und Namenskonventionen für Structures, StructureSets, Biome-Tags, Template Pools, Processor Lists, NBT und Loot umsetzen;
- Ressourcen-Ladetest im Client und Dedicated Server etablieren;
- noch keine vollständige Großstruktur bauen.

### 2. Abandoned Factory Prototype

- minimale datengetriebene Jigsaw-Struktur;
- Eingang, Maschinenhalle, Warehouse, Office und Endstück;
- Biome-Tag, StructureSet, Processor List und einfacher Loot;
- `/locate structure megastructures:abandoned_factory`, Rotation und Serverladen testen.

### 3. Factory vollständig

- Exterior, Main Interior, Administration und Underground ausbauen;
- Varianten, Schäden, Geheimnisse und abgestuften Loot ergänzen;
- Größe, Terrain-Anpassung, Spawn-Rate und Performance über mehrere Seeds balancieren.

### 4. Abandoned Estate

- kontrollierte Flügel-, Raum-, Dach-, Garten- und Kellermodule;
- glaubwürdige Gesamtsilhouette und vertikale Wege sicherstellen.

### 5. Grand Desert Pyramid

- deterministische Shell aus mehreren Templates;
- begrenzte modulare Innenräume, Fallen und tiefe Loot-Zonen;
- Wüstenfundament und Rotation testen.

### 6. Abandoned Port Town

- Küsten- und Wasserprüfung als technischen Spike umsetzen;
- Hafenanker, Lighthouse, Land-/Wasserpools und Schiffe entwickeln;
- mehrere Küstenformen testen.

### 7. Mountain Fortress

- Berg- und Hangprüfung als technischen Spike umsetzen;
- äußere Festung, vertikale Verbindungen und Berginnenräume entwickeln;
- Terrainöffnungen und Weltgrenzen prüfen.

### 8. Grand Village

- Zentrum, Hauptstraßen und kontrollierte Bezirke umsetzen;
- 20 bis 40 Gebäude beziehungsweise Module ohne chaotischen Sprawl anstreben;
- Villager- und Performanceverhalten prüfen.

### 9. Tropical Island

- prozedurales Insel-Terrain zuerst als begrenzten Performance-Spike entwickeln;
- Küste, Lagune, Relief und Chunkübergänge validieren;
- danach Ruinen, Hütten, Vegetation, Schiffe und Schatzorte ergänzen.

### 10. Lost Ruined City

- endlichen Makroplan für Zentrum, Hauptstraßen, Grenzen und Bezirke entwickeln;
- zentrale Tempellandmarke, Ruinenmodule und Katakomben ergänzen;
- Größe und Generierungszeit strikt begrenzen.

### 11. Gesamt-Balancing

- Spawn-Häufigkeiten über mehrere Seeds messen;
- Terrain, Loot, Schwierigkeitsgrad und Erkundungsdauer ausgleichen;
- Client, Dedicated Server, Multiplayer und Performance prüfen;
- Registry-, Codec-, Tag-, Pool-, Template- und Loot-Warnungen beseitigen.

### 12. Release

- vollständigen `gradlew build` ausführen;
- Release-JAR prüfen;
- Installation, Build und Strukturübersicht dokumentieren;
- alle acht Strukturen in neuen Welten und per `/locate structure` validieren.

## Meilensteinregel

Jede Phase endet mit einem erfolgreichen Build und allen in dieser Phase möglichen Laufzeitprüfungen. Ein späterer Abschnitt beginnt erst, wenn technische Fehler des vorherigen Abschnitts behoben sind.
