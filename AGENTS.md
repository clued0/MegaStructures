# Arbeitsregeln für Mega Structures

## Kommunikation

- Mit dem Projektinhaber ausschließlich auf Deutsch kommunizieren.
- Technische Bezeichner, Code, Resource Locations und originale Tool-Ausgaben dürfen Englisch bleiben.
- Englische Fehlermeldungen unmittelbar auf Deutsch erklären.

## Projektidentität

- Mod-Name: `Mega Structures`
- Mod-ID: `megastructures`
- Java-Package: `com.megastructures`
- Ziel: Minecraft Java Edition 26.2 mit Fabric und Java 25

## Inhaltliche Grenzen

- Keine eigenen Blöcke, Items, Erze, Mobs, Biome oder Dimensionen hinzufügen.
- Ausschließlich Vanilla-Inhalte verwenden.
- Der Schwerpunkt liegt auf Erkundung, Architektur, Atmosphäre, Geheimnissen, Loot und Schwierigkeit.
- Es gibt genau acht große Strukturfamilien; neue Familien nur nach ausdrücklicher Entscheidung des Projektinhabers.

## Implementierung

- Vor Änderungen immer den vorhandenen Stand prüfen.
- Fabric- und Minecraft-APIs anhand der tatsächlich verwendeten 26.2-Abhängigkeiten verifizieren.
- Datengetriebene Worldgen-Ressourcen gegenüber unnötigem Java-Code bevorzugen.
- Worldgen muss Dedicated-Server-kompatibel bleiben und darf nicht von Client-Klassen abhängen.
- Große Strukturen kontrolliert modularisieren; Jigsaw-Wachstum klar begrenzen.
- Keine teuren Tick-Systeme oder unnötigen Entities beziehungsweise Block Entities einführen.
- Änderungen klein, fokussiert und testbar halten.
- Fehler nicht überspringen und Funktion nur nach realer Prüfung behaupten.
- Keine destruktiven Git-Befehle ohne ausdrückliche Anweisung verwenden.

## Reihenfolge

1. Zuverlässiges Fabric-Grundprojekt
2. Dokumentation und Worldgen-Architektur
3. Wiederverwendbares Registrierungs-Framework
4. Minimaler Prototyp `megastructures:abandoned_factory`
5. Technische Tests des Prototyps
6. Schrittweiser Ausbau der Factory
7. Erst danach die übrigen sieben Strukturen

Die vollständige Phasenplanung wird in `docs/ROADMAP.md` gepflegt.

