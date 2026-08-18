# Worldgen-Architektur

## Zweck und Stand

Dieses Dokument beschreibt die technische Worldgen-Architektur von Mega Structures für Minecraft Java Edition 26.2 mit Fabric. Es ist das Ergebnis von Phase 2. In dieser Phase wurden noch keine Strukturen, StructureSets, Template Pools, Processor Lists, Loot Tables oder NBT-Templates für die Mod implementiert.

Die Architektur basiert nicht auf älteren Tutorials, sondern auf:

- dem im Projekt aufgelösten Minecraft-Common-Artefakt für 26.2;
- den mit Loom 1.17.19 und Vineflower erzeugten Minecraft-26.2-Quellen;
- Fabric API `0.157.0+26.2` und den tatsächlich aufgelösten Teilmodulen;
- den in Minecraft 26.2 ausgelieferten Vanilla-Strukturen, StructureSets, Pools, Prozessoren, Biome-Tags, Loot Tables und NBT-Templates;
- der aktuellen offiziellen [Fabric-Datagen-Dokumentation](https://docs.fabricmc.net/develop/data-generation/setup).

## Verifizierte Minecraft-26.2-API

### `Structure`

`net.minecraft.world.level.levelgen.structure.Structure` ist die gemeinsame Basisklasse. Ihre `StructureSettings` werden über einen Codec geladen und enthalten:

- `biomes`: zulässige Biome oder ein Biome-Tag;
- `spawn_overrides`: optionale Spawn-Überschreibungen;
- `step`: Generierungsschritt;
- `terrain_adaptation`: Geländeanpassung.

Die Biome-Prüfung erfolgt am Startpunkt des erzeugten `GenerationStub`. Sie prüft nicht automatisch die gesamte spätere Bounding Box. Ein Biome-Tag allein kann daher weder eine echte Küstenlage noch einen ausreichend großen Berg oder einen geschlossenen Ozeanbereich garantieren.

Eigene Spezialstrukturen können `findGenerationPoint(...)` überschreiben und bei ungeeignetem Terrain `Optional.empty()` zurückgeben. Das ist der vorgesehene Ansatz für spätere standortabhängige Strukturen.

### `JigsawStructure`

`net.minecraft.world.level.levelgen.structure.structures.JigsawStructure` ist in 26.2 `final` und bereits als `minecraft:jigsaw` registriert. Eine gewöhnliche Jigsaw-Struktur benötigt daher keinen eigenen `StructureType` und keine Java-Registrierung.

Der Codec unterstützt aktuell:

- `start_pool`;
- optional `start_jigsaw_name`;
- `size` von 0 bis 20;
- `start_height` als `HeightProvider`;
- `use_expansion_hack`;
- optional `project_start_to_heightmap`;
- `max_distance_from_center` mit horizontaler und optional vertikaler Grenze;
- optionale `pool_aliases`;
- optionale `dimension_padding`;
- optionale `liquid_settings`.

Wichtige harte Grenzen:

- Die horizontale Maximaldistanz liegt bei 128 Blöcken vom Zentrum.
- Bei jeder `terrain_adaptation` außer `none` reserviert der Codec zwölf Blöcke Rand. Damit sind höchstens 116 Blöcke horizontale Distanz zulässig.
- `size` ist auf maximal 20 Jigsaw-Tiefen begrenzt.
- Eine einzelne Jigsaw-Struktur mit Terrain-Anpassung kann damit höchstens ungefähr 232 Blöcke Gesamtbreite abdecken. Das ist keine Garantie, dass Pools diesen Raum vollständig füllen.

`JigsawPlacement` hält einen freien dreidimensionalen Kollisionsraum als `VoxelShape`. Ein neues Teil wird nur platziert, wenn seine Bounding Box nicht mit belegtem Raum kollidiert. Das verhindert überlappende Module, ersetzt aber keine semantische Layoutplanung.

### Wachstums- und Terminierungsverhalten

An jedem Connector wird der referenzierte Pool zufällig durchlaufen. Ist die aktuelle Tiefe noch nicht am Maximum, werden dessen normale Elemente berücksichtigt. Danach werden die Elemente des Fallback-Pools geprüft. Am Tiefenlimit wird nur noch der Fallback-Pool geprüft.

Folgerungen für Mega Structures:

- Jeder verzweigende Pool braucht einen absichtlich entworfenen Fallback.
- Fallback-Pools enthalten Endstücke oder verweisen auf `minecraft:empty`.
- Endstücke dürfen keine erneut expandierenden Außen-Connectoren besitzen.
- `empty_pool_element` kann mit kontrollierter Gewichtung optionale Äste beenden.
- `size` und `max_distance_from_center` werden immer gemeinsam gesetzt.
- Connector-Kategorien werden nach Funktion getrennt, zum Beispiel `main_hall`, `side_room`, `exterior`, `underground` und `endcap`.
- `placement_priority` steuert, welche Quell-Connectoren früher abgearbeitet werden; `selection_priority` priorisiert Ziel-Connectoren. Beide werden nur gezielt verwendet und nicht als Ersatz für saubere Pools missbraucht.

### `StructureSet` und `StructurePlacement`

`StructureSet` enthält gewichtete Structure-Einträge und genau eine Placement-Konfiguration. Für Mega Structures ist zunächst `minecraft:random_spread` vorgesehen.

`RandomSpreadStructurePlacement` unterstützt:

- `spacing` von 0 bis 4096 Chunks;
- `separation` von 0 bis 4096 Chunks, zwingend kleiner als `spacing`;
- `spread_type`, standardmäßig `linear`;
- einen nichtnegativen `salt`;
- optionale `frequency` von 0 bis 1;
- optional `frequency_reduction_method`, standardmäßig `default`;
- optional `locate_offset`;
- optional eine `exclusion_zone`.

Die `exclusion_zone` ist in der tatsächlichen 26.2-Klasse als veraltet markiert und wird nicht als Grundlage unserer Architektur eingeplant.

`spacing` definiert die Größe der Zufallsrasterzelle in Chunks. `separation` verkleinert den möglichen Offset innerhalb der Zelle und beeinflusst dadurch den Mindestabstand benachbarter Kandidaten. `frequency` verwirft zusätzlich einen Anteil der Rasterkandidaten. Keiner dieser Werte garantiert eine erfolgreiche Struktur: Biome- und spätere Standortprüfungen können den Kandidaten ebenfalls ablehnen.

### Template Pools und Pool-Elemente

`StructureTemplatePool` ist eine Dynamic Registry. Ein Pool enthält:

- einen Fallback-Pool;
- gewichtete Elemente mit Gewichten von 1 bis 150.

Die moderne Standardwahl ist `minecraft:single_pool_element`. Das in vielen Vanilla-Dörfern verwendete `legacy_single_pool_element` bleibt aus Kompatibilitätsgründen vorhanden, wird für neue Mega-Structures-Templates aber nicht als Standard verwendet.

Relevante Elementtypen sind:

- `single_pool_element` für ein NBT-Template;
- `list_pool_element` für mehrere gemeinsam platzierte Elemente;
- `feature_pool_element` für kleine platzierte Features;
- `empty_pool_element` zur kontrollierten Beendigung.

Projektionen:

- `rigid`: Das Modul bleibt geometrisch unverändert. Das ist der Standard für Gebäude, Innenräume, mehrgeschossige Komplexe und unterirdische Gänge.
- `terrain_matching`: Fügt einen `GravityProcessor` mit `WORLD_SURFACE_WG` und Offset `-1` hinzu. Das eignet sich für Straßen, schmale Wege, Bodendekorationen und ausgewählte Fundamente, aber nicht für zusammenhängende Gebäude. Jedes Blockelement kann auf die Oberfläche projiziert werden und dadurch Architektur verformen.

### Processor Lists

`StructureProcessorList` ist ebenfalls eine Dynamic Registry. Minecraft 26.2 registriert unter anderem:

- `rule`;
- `block_rot`;
- `gravity`;
- `block_ignore`;
- `protected_blocks`;
- `capped`;
- `block_age`;
- `jigsaw_replacement`;
- `lava_submerged_block`;
- `nop`.

Für Mega Structures werden Processor Lists vor allem für folgende Aufgaben eingesetzt:

- deterministische Alterung und Beschädigung;
- zufälliges Entfernen ausgewählter, ausdrücklich markierter Blöcke;
- Ersetzen intakter Varianten durch verwitterte oder rissige Vanilla-Blöcke;
- regionsspezifische Materialvarianten;
- Schutz nicht ersetzbarer Weltblöcke.

`block_rot` darf nicht pauschal über tragende Architektur laufen. Rottable-Block-Tags oder gezielte `rule`-Prädikate begrenzen den Effekt. Wesentliche Wege, Connectoren, Loot-Räume und Redstone-Mechaniken müssen nach der Verarbeitung funktionsfähig bleiben.

### Terrain Adaptation

Minecraft 26.2 bietet exakt:

- `none`;
- `bury`;
- `beard_thin`;
- `beard_box`;
- `encapsulate`.

Geplante Verwendung:

- `beard_thin`: oberirdische, an den Boden angeschlossene Komplexe wie Factory, Estate oder Village;
- `beard_box`: größere unterirdische oder stark eingebettete Bereiche;
- `encapsulate`: vollständig unterirdische Komplexe, wenn umgebendes Terrain geschlossen werden soll;
- `bury`: nur nach konkreten Generationstests;
- `none`: freistehende Teile, Wasserbauten oder eigene Terrain-Logik.

Terrain Adaptation glättet Übergänge, prüft aber keine Standortqualität. Große Fundamente, Hangtauglichkeit, Küstenverlauf und Wasserausdehnung benötigen weiterhin passende Module oder Java-basierte Standortprüfungen.

### Flüssigkeiten und Dimensionsränder

`liquid_settings` unterstützt `apply_waterlogging` und `ignore_waterlogging`. Der Jigsaw-Standard ist `apply_waterlogging`. Port-, Insel- und Unterwasserteile müssen diesen Wert bewusst wählen und in mehreren Wasserständen getestet werden.

`dimension_padding` kann einen sicheren Abstand zu oberem und unterem Weltlimit vorgeben. Das ist besonders für Mountain Fortress, tiefe Tunnel und hohe Türme relevant.

### Struktur-NBT und Jigsaw-Connectoren

Struktur-Templates werden unter `data/<namespace>/structure/<pfad>.nbt` geladen. `StructureTemplateManager` unterstützt komprimiertes NBT aus Ressourcen und aus dem `generated`-Verzeichnis einer Entwicklungswelt.

Der Structure Block in Minecraft 26.2 begrenzt Größe und Offset auf 48 Blöcke je Achse. Große Bauwerke müssen deshalb aus Modulen bestehen; ein 120 Blöcke breiter Pyramidenkörper oder eine ganze Stadt kann nicht sinnvoll als ein einzelnes, normal erstelltes Structure-Block-Template gepflegt werden.

Jigsaw-Blöcke speichern unter anderem:

- `name`;
- `target`;
- `pool`;
- `joint` (`aligned` oder `rollable`);
- `final_state`;
- `placement_priority`;
- `selection_priority`.

Ein Anschluss passt, wenn die Fronten entgegengesetzt zeigen, der Joint kompatibel ist und `source.target` gleich `target.name` ist.

NBT-Dateien werden nicht manuell erfunden. Der vorgesehene Workflow ist:

1. Modul in einer dedizierten Entwicklungswelt bauen.
2. Bounding Box kleiner oder gleich 48 × 48 × 48 halten.
3. Jigsaw-Blöcke und Container-Loot-Referenzen im Spiel setzen.
4. Mit einem Structure Block unter dem Namespace `megastructures` speichern.
5. Die erzeugte Datei aus dem Weltordner `generated/megastructures/structure/` nach `src/main/resources/data/megastructures/structure/` übernehmen.
6. Template im Spiel laden, rotieren und an allen Connectoren testen.

### Loot Tables

Loot Tables sind in 26.2 Registry-Daten unter dem Singularpfad `data/megastructures/loot_table/...`. Für Container verwenden wir Tabellen vom Typ `minecraft:chest`.

Container in NBT-Templates referenzieren eine Loot Table, statt feste Inventare zu speichern. Bei der Template-Platzierung setzt Minecraft einen zufälligen `LootTableSeed`. Dadurch bleiben mehrere Instanzen derselben Struktur zufällig.

Geplante Ebenen:

- `common`: Versorgung und einfache Materialien;
- `medium`: nützliche Ressourcen, Bücher, Eisen, Gold und Smaragde;
- `secure`: seltenere Belohnungen hinter Nebenwegen oder Gefahren;
- `vault`: sehr seltene hochwertige Vanilla-Beute.

Loot wird bevorzugt mit `SimpleFabricLootTableSubProvider` erzeugt oder als gut überprüfbares JSON gepflegt. Es gibt keine Laufzeitmanipulation bestehender Vanilla-Loot-Tables und keine hartcodierten Inventare in Java.

## Datengetriebene Ressourcen

Die normale Strukturkette liegt vollständig unter `src/main/resources/data/megastructures/`:

```text
worldgen/structure/<struktur>.json
worldgen/structure_set/<struktur>.json
worldgen/template_pool/<familie>/<pool>.json
worldgen/processor_list/<prozessor>.json
tags/worldgen/biome/has_structure/<struktur>.json
structure/<familie>/<modul>.nbt
loot_table/chests/<familie>/<stufe>.json
```

Für eine gewöhnliche `minecraft:jigsaw`-Struktur ist kein Java-Registrierungsaufruf notwendig. Die Dynamic Registries lesen diese Dateien beim Laden der Server-Daten.

## Rolle von Fabric-Datagen

Die im Projekt vorhandene Fabric Data Generation API bietet in 26.2:

- `DataGeneratorEntrypoint` einschließlich `buildRegistry(RegistrySetBuilder)`;
- `FabricDynamicRegistryProvider` für Dynamic Registries;
- `FabricTagsProvider<T>` für Biome-Tags und andere Tags;
- `SimpleFabricLootTableSubProvider` für Chest-Loot.

Datagen ist Build-Zeit-Hilfe, keine Worldgen-Laufzeitlogik. Für Mega Structures gilt:

- Gut lesbare und häufig zu justierende StructureSets, Jigsaw-Strukturen, Pools und Processor Lists dürfen direkt als JSON gepflegt werden.
- Wiederholte Tags und Loot Tables sollen bevorzugt per Datagen erzeugt werden, sobald Phase 3 den Datagen-Workflow einrichtet.
- Die Ausgabe wird explizit in ein festes Ressourcenverzeichnis geschrieben und in den Build eingebunden, damit es keine Abhängigkeit von IDE-Standardeinstellungen gibt.
- Binäre NBT-Templates werden weiterhin im Spiel erstellt und nicht durch einen selbst geschriebenen NBT-Generator ersetzt.

## Wann Java erforderlich ist

Java wird nur eingesetzt, wenn Vanilla-Daten die Anforderung nicht zuverlässig ausdrücken können:

1. Prüfung eines größeren Standortbereichs auf Küste, Wasser, Höhe, Relief oder Hangrichtung.
2. Prozedurale Erzeugung einer echten Inseloberfläche über viele Chunks.
3. Deterministische Makro-Layouts, die die 128-Block-Jigsaw-Grenze überschreiten oder eine feste Silhouette garantieren müssen.
4. Eigene `StructurePiece`-Logik für chunkweise Terrain-Erzeugung.

Dann wird ein eigener `Structure`-Untertyp mit `MapCodec` als `StructureType` registriert. Wenn eigene Piece-Klassen gespeichert werden müssen, wird zusätzlich ein `StructurePieceType` registriert. Client-Klassen sind in diesem Pfad verboten.

Wir implementieren nicht vorsorglich einen universellen Terrain-Generator. Jede Spezialstruktur erhält erst nach einem kleinen technischen Spike die minimal nötige Java-Schicht.

## Wiederverwendbares System

### Ressourcenorganisation

Jede Familie erhält denselben logischen Aufbau:

```text
<familie>/start
<familie>/main
<familie>/side
<familie>/exterior
<familie>/underground
<familie>/endcaps
```

Nur tatsächlich benötigte Pools werden angelegt. Connector-Namen enthalten Familie und Funktion, damit Module verschiedener Familien nicht versehentlich verbunden werden.

### Registry- und Schlüsselorganisation

In Phase 3 werden zentrale Resource Keys nur für Inhalte angelegt, die Java oder Datagen referenzieren muss. Reine JSON-Verweise bleiben Resource Locations in den Datendateien. Geplante Pakete:

- `com.megastructures.worldgen` für gemeinsame Schlüssel und spätere Spezialstrukturen;
- `com.megastructures.datagen` im Datagen-Source-Set für Provider;
- keine leeren Registry-Abstraktionen.

### Spawn-Raten

Die Seltenheit wird in drei Stufen geplant:

- ungewöhnlich: `abandoned_estate`, `grand_village`;
- selten: `abandoned_factory`, `grand_desert_pyramid`, `abandoned_port_town`, `mountain_fortress`;
- sehr selten: `tropical_island`, `lost_ruined_city`.

Phase 2 legt bewusst noch keine endgültigen Zahlen fest. Die Werte werden so bestimmt:

1. Einen Bereich für `spacing` und `separation` anhand der Strukturbreite festlegen, sodass benachbarte Bounding Boxes nicht typischerweise kollidieren.
2. Einen eindeutigen Salt pro StructureSet wählen und dokumentieren.
3. Falls Rasterabstand allein nicht genügt, `frequency` zusätzlich reduzieren.
4. Mindestens mehrere hunderttausend Chunks über mehrere Seeds statistisch prüfen.
5. Kandidaten, erfolgreiche Starts und tatsächliche Abstände getrennt messen, weil Biome- und Standortablehnung die reale Dichte senken.
6. Erst danach Werte als Balance-Standard festschreiben.

Vanilla-Vergleichswerte aus 26.2 dienen nur als Kalibrierung: Dörfer verwenden beispielsweise `spacing: 34` und `separation: 8`, Woodland Mansions `spacing: 80`, `separation: 20` und `triangular`. Diese Werte werden nicht blind kopiert.

## Terrain-Integration

### Standard-Jigsaw-Strukturen

Für Factory, Estate und Grand Village kombinieren wir:

- passende Biome-Tags;
- `project_start_to_heightmap: WORLD_SURFACE_WG`;
- überwiegend `rigid` für Architektur;
- `terrain_matching` nur für Wege, Bodenplatten und geeignete Außenmodule;
- `beard_thin` als Ausgangspunkt;
- Fundamentsockel oder Keller, die kleine Höhendifferenzen visuell aufnehmen.

### Standortprüfende Jigsaw-Strukturen

Port Town und Mountain Fortress benötigen einen eigenen `Structure`-Typ, der vor `JigsawPlacement.addPieces(...)` eine kleine, feste Zahl von Heightmap- und Biome-Proben nimmt.

Die Prüfung bleibt begrenzt:

- keine vollständige Block-für-Block-Suche über die spätere Strukturfläche;
- keine Chunk-Erzeugung außerhalb der vorhandenen Worldgen-Kontexte;
- feste Stichprobenmuster und frühzeitiger Abbruch;
- deterministische Ergebnisse aus Seed und Startchunk.

### Prozedurale Insel

Tropical Island verwendet eine eigene Struktur mit chunkweise platzierten Terrain-Pieces. Ein deterministisches Höhenfeld formt Küste, Strand, erhöhtes Zentrum, Buchten, Lagune und Felsbereiche aus Vanilla-Blöcken. NBT-Templates oder kleine, begrenzte Jigsaw-Pools setzen anschließend Ruinen, Hütten, Lager, Schiffe und Schatzorte.

Die Insel wird nicht als einzelnes NBT und nicht als massiver zylindrischer Sandkörper gespeichert. Vor Implementierung werden in einem Spike Radius, Chunkgrenzen, Flüssigkeitsübergänge und Generierungszeit gemessen.

### Kontrollierte Makro-Layouts

Grand Desert Pyramid und Lost Ruined City benötigen erkennbare Gesamtformen. Ein späterer Java-Makroplaner darf eine endliche Liste von Shell-, Straßen-, Distrikt- oder Ankerteilen erzeugen. Lokale Variation kann innerhalb dieser fest begrenzten Bereiche über kleine Jigsaw-Pools erfolgen.

Der Makroplan enthält immer eine harte maximale Anzahl an Distrikten und Teilen. Es gibt keine rekursive Expansion ohne globales Limit.

## Abandoned Factory als Pilot

Der erste technische Prototyp bleibt vollständig datengetrieben und verwendet `minecraft:jigsaw`.

Geplanter Minimalumfang:

- ein Start-/Eingangsmodul;
- eine Maschinenhalle;
- ein Warehouse;
- ein Office;
- ein Endstück;
- ein kleiner Weathering-Processor;
- ein Factory-Biome-Tag;
- ein eigenes StructureSet;
- mindestens eine einfache Chest-Loot-Table.

Geplante Eigenschaften:

- alle Gebäudeteile `rigid`;
- `WORLD_SURFACE_WG` für den Start;
- zunächst geringe `size` und `max_distance_from_center`;
- explizite Endcap-Fallbacks;
- `beard_thin` nur nach Sichtprüfung;
- keine Entities und möglichst wenige Block Entities;
- keine Spezial-Java-Struktur in der ersten Version.

Der Pilot beweist Registry-Laden, `/locate structure`, natürliche Platzierung, Rotation, Pool-Verknüpfung, Prozessoren, Loot und Dedicated-Server-Sicherheit. Erst nach diesen Tests wird die Factory vergrößert.

## Performance-Risiken und Gegenmaßnahmen

| Risiko | Gegenmaßnahme |
|---|---|
| Zu viele Jigsaw-Teile | Kleine Tiefen, begrenzte Distanz, Endcaps, leere Elemente und Messung der durchschnittlichen Teilzahl |
| Große NBT-Platzierungen | Module unter 48 Blöcken je Achse, logisch geschnittene Templates und keine monolithischen Mega-NBTs |
| Übermäßige Block Entities | Container, Öfen, Hopper und Redstone nur dort einsetzen, wo sie spielerisch oder visuell nötig sind |
| Entity-Spitzen | Mobs nicht massenhaft im NBT speichern; Vanilla-Spawns oder wenige gezielte Marker verwenden |
| Teure Standortsuche | Konstante, kleine Stichprobenmuster und früher Abbruch |
| Teure prozedurale Insel | Chunkweise Pieces, deterministische einfache Noise-Funktionen und keine globalen Nachbearbeitungsdurchläufe |
| Redstone-Updates beim Platzieren | Mechanismen klein halten, stabile Ausgangszustände speichern und Testgeneration profilieren |
| Terrain-Nachbearbeitung | Vanilla Terrain Adaptation bevorzugen; eigenes `afterPlace` nur bei nachgewiesenem Bedarf |
| Datapack-Fehler | Datagen/Codec-Validierung, Client- und Serverstart sowie Logprüfung in jedem Meilenstein |
| Unkontrollierte Loot-Menge | Containerzahl pro Modul begrenzen und Tabellen nach tatsächlicher Strukturhäufigkeit balancieren |

## Validierung

Ein erfolgreicher `gradlew build` prüft Java und Ressourcenverpackung, lädt aber nicht automatisch alle Worldgen-JSONs in einem Spielserver. Ab Phase 3 umfasst die Mindestprüfung daher:

1. `gradlew build`;
2. gegebenenfalls `runDatagen` mit strikter Validierung;
3. Entwicklungsclient bis zum Hauptmenü;
4. Dedicated-Serverstart oder gleichwertiger serverseitiger Ressourcen-Ladetest;
5. neue Testwelt;
6. `/locate structure megastructures:<id>`;
7. Generation mehrerer Instanzen und Rotationen;
8. Prüfung von `latest.log` auf Registry-, Codec-, Pool-, Tag-, Loot- und Templatefehler.

