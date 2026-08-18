# Strukturkonzepte

## Gemeinsame Leitlinien

Alle acht Strukturfamilien verwenden ausschließlich Vanilla-Blöcke, -Items, -Mobs und -Mechaniken. Größenangaben sind Entwurfsziele und keine Zusage für eine exakte Bounding Box. Technische Stabilität, Terrain-Integration und Erkundungsqualität haben Vorrang.

Endgültige `spacing`-, `separation`- und `frequency`-Werte werden erst nach Mehrseed-Tests festgelegt. Die Seltenheitsstufe in diesem Dokument beschreibt die relative Zielhäufigkeit.

## 1. Abandoned Estate

### Grundidee

Ein verlassenes, überwuchertes Großanwesen mit viktorianisch inspirierter Vanilla-Architektur, klaren Raumfunktionen, beschädigten Flügeln, Garten und unterirdischen Geheimnissen.

### Ungefähre Größe

- Zielbreite: etwa 100 bis 160 Blöcke;
- zwei bis vier oberirdische Ebenen;
- Keller-, Tunnel- und Gartenbereiche;
- Erkundungsumfang ungefähr auf Woodland-Mansion-Niveau.

### Geplante Module

- Eingang und große Halle;
- Bibliothek, Speisesaal, Küche und Study;
- Schlafzimmer- und Dienerflügel;
- Dachboden und beschädigte Dachstücke;
- Keller, Weinkeller und Geheimgänge;
- Hof, Garten, Brunnen und Ställe;
- Endcaps für eingestürzte oder verriegelte Bereiche.

### Worldgen-Strategie

Hybrid innerhalb einer datengetriebenen Jigsaw-Struktur: größere feste NBT-Raumgruppen und Flügelsegmente werden durch stark typisierte, begrenzte Pools verbunden. Die äußere Silhouette darf nur aus kompatiblen Flügel- und Dachkategorien wachsen. Kein freies Raumlabyrinth.

### Biome und Terrain

Wald, Dark Forest und ähnliche geeignete, ausreichend bewachsene Oberflächen. Startprojektion auf `WORLD_SURFACE_WG`, Gebäude `rigid`, ausgewählte Gartenwege `terrain_matching`, zunächst `beard_thin`. Fundamente und Keller kaschieren kleine Höhenunterschiede.

### Seltenheit

Ungewöhnlich innerhalb der Mod, aber klar seltener als ein normales Vanilla-Dorf.

### Besondere technische Herausforderungen

- geschlossene und glaubwürdige Dachsilhouette trotz Variation;
- Flügel dürfen sich nicht gegenseitig blockieren;
- vertikale Verbindung von Keller, Geschossen und Dachboden;
- Schäden dürfen Wege und Connectoren nicht unspielbar machen.

## 2. Grand Village

### Grundidee

Eine geplante Siedlung mit Zentrum, Straßen, Bezirken und ungefähr 20 bis 40 größeren Gebäuden oder Gebäudemodulen.

### Ungefähre Größe

- etwa 160 bis 230 Blöcke Durchmesser;
- ein bis drei Geschosse pro Gebäude;
- mehrere erkennbare Bezirke.

### Geplante Module

- zentraler Markt und Town Hall;
- Haupt- und Nebenstraßen;
- Wohn-, Landwirtschafts-, Handels- und Handwerksbezirke;
- Häuser, Werkstätten, Lager, Ställe und Farmen;
- Mauern, Teilmauern, Tore und Wachtürme;
- Parks, Brunnen und Plätze;
- Straßen- und Bezirks-Endstücke.

### Worldgen-Strategie

Datengetriebene Jigsaw-Struktur nach dem Prinzip „Zentrum → kontrollierte Hauptstraßen → Bezirksanker → begrenzte Nebenstraßen → Endcaps“. Straßen verwenden teilweise `terrain_matching`, Gebäude und Plätze bleiben `rigid`. Separate Connectoren verhindern, dass Gebäude wie Straßen weiterwachsen.

### Biome und Terrain

Plains, Meadow und später geprüfte flachere Varianten. Der Biome-Tag bestimmt nur den Start. Große Höhensprünge werden durch kurze Straßenäste, Fundamente und eine konservative Distanz begrenzt.

### Seltenheit

Ungewöhnlich, aber deutlich seltener als Vanilla-Dörfer.

### Besondere technische Herausforderungen

- erkennbare Stadtplanung statt chaotischem Jigsaw-Sprawl;
- kontrollierte Gebäudenzahl innerhalb der Jigsaw-Grenze;
- sichere Villager-Platzierung ohne Entity-Spitzen;
- Straßen auf moderatem Relief ohne verzogene Häuser.

## 3. Tropical Island

### Grundidee

Eine echte tropische Insel als Landschaftslandmarke mit Küste, Strand, erhöhtem Zentrum, Lagune, Buchten, Felsen, Höhlen, Vegetation, Schiffen, Lagern und verstecktem Schatz.

### Ungefähre Größe

- etwa 150 bis 300 Blöcke Durchmesser;
- deutlich sichtbares Höhenprofil über dem Meer;
- optionale Unterwasser- und Höhlenbereiche.

### Geplante Module

- prozedurale Küsten-, Strand-, Kern-, Lagunen- und Felspieces;
- Vanilla-Palmen als kleine Templates oder Features;
- Ruinen, Camps und Fischerhütten;
- Schiffswracks und größere gebaute Schiffe;
- Höhlen- und Schatzmodule.

### Worldgen-Strategie

Spezielle hybride Lösung. Ein eigener Java-`Structure`-Typ prüft einen ausreichend großen Ozeanbereich und erzeugt eine deterministische, chunkweise Inseloberfläche aus Vanilla-Blöcken. Kleine feste NBT-Templates und begrenzte Jigsaw-Pools setzen Architektur und Dekoration auf geeignete Anker.

Die Insel ist ausdrücklich kein einzelnes riesiges NBT und kein massiver Sandblock. Ein radiales beziehungsweise elliptisches Höhenfeld mit mehreren Noise-Ebenen modelliert natürliche Küsten, Buchten, Lagune und Relief.

### Biome und Terrain

Geeignete warme oder gemäßigte Ozeanregionen mit ausreichender Wassertiefe und freiem Radius. Die Standortprüfung muss Biome, Ozeanboden, Meereshöhe und Abstand zu großen Landmassen berücksichtigen.

### Seltenheit

Sehr selten.

### Besondere technische Herausforderungen

- Chunkgrenzen ohne sichtbare Nähte;
- akzeptable Generierungszeit bei bis zu 300 Blöcken Durchmesser;
- glaubwürdige Wasser- und Strandübergänge;
- Höhlen und Lagune ohne Flüssigkeitsfehler;
- `/locate structure` muss trotz eigener Terrain-Pieces funktionieren.

## 4. Grand Desert Pyramid

### Grundidee

Eine monumentale Wüstenpyramide mit klarer Außensilhouette, mehreren Ebenen, unterirdischem Tempel, Fallen, falschen Wegen und tiefem Schatzbereich.

### Ungefähre Größe

- etwa 70 bis 120 Blöcke breit;
- etwa 40 bis 70 Blöcke hoch;
- zusätzliche unterirdische Ebenen.

### Geplante Module

- feste Shell-Segmente für Basis, Flanken, Ecken und Spitze;
- Eingang und zentrale Halle;
- Korridore, Treppen, Schächte und Kammern;
- Grab-, Fallen-, Schatz- und Endräume;
- unterirdische Tempel- und Geheimsegmente.

### Worldgen-Strategie

Hybride, deterministische Makrostruktur. Wegen des 48-Block-Limits der Structure Blocks wird die äußere Pyramide in feste NBT-Segmente geteilt und von einer späteren kontrollierten Strukturklasse in garantierter Anordnung platziert. Innenräume dürfen innerhalb klarer Zonen kleine, begrenzte Jigsaw-Pools verwenden.

### Biome und Terrain

Desert. Die Basis wird anhand mehrerer Heightmap-Punkte ausgerichtet. Fundament- und Sockelstücke gleichen moderate Unterschiede aus; starke Hänge führen zur Ablehnung des Standorts.

### Seltenheit

Selten.

### Besondere technische Herausforderungen

- perfekte, rotationssichere Gesamtsilhouette aus mehreren NBTs;
- keine sichtbaren Spalten zwischen Shell-Segmenten;
- Fallen müssen nach Rotation funktionieren;
- Sand, Höhlen und Oberflächenrelief dürfen Innenräume nicht zerstören.

## 5. Abandoned Factory

### Grundidee

Ein verlassenes Industrieareal mit Maschinenhallen, Warehouse, Verwaltung, Ladebereich, Schienen, Schornsteinen, Wartungstunneln und gesichertem Lager.

### Ungefähre Größe

- Prototyp zunächst ungefähr 50 bis 80 Blöcke;
- Vollausbau ungefähr 120 bis 200 Blöcke;
- mehrere Hallenhöhen sowie Keller und Tunnel.

### Geplante Module

- Gatehouse und Eingang;
- Maschinenhalle und Boiler Room;
- Warehouse und Loading Dock;
- Office, Management, Break Room und Archiv;
- Rail Yard, Schornsteine und Storage Yard;
- Wartungstunnel, Utility Rooms, Basement und Vault;
- eingestürzte oder versiegelte Endcaps.

### Worldgen-Strategie

Der Prototyp ist eine vollständig datengetriebene `minecraft:jigsaw`-Struktur mit wenigen `rigid`-NBT-Modulen. Später werden Pools nach Exterior, Main Interior, Administration und Underground getrennt. Eine Java-Standortprüfung wird nur ergänzt, wenn Mehrseed-Tests zeigen, dass Biome, Heightmap und Fundamente nicht genügen.

### Biome und Terrain

Plains, Taiga und geeignete gemäßigte, nicht extreme Oberflächen. Startprojektion auf `WORLD_SURFACE_WG`; zunächst `beard_thin` testen. Außenplatten können gezielt Terrainübergänge aufnehmen, Gebäudeteile bleiben `rigid`.

### Seltenheit

Selten.

### Besondere technische Herausforderungen

- große Hallen ohne leere Kistenarchitektur;
- kontrollierte Verbindung oberirdischer und unterirdischer Pools;
- visuell glaubwürdige Maschinen mit wenigen aktiven Block Entities;
- Schienen und Redstone dürfen durch Prozessoren nicht brechen.

## 6. Abandoned Port Town

### Grundidee

Eine verlassene Küstensiedlung mit Hafenbecken, Piers, Warehouses, Häusern, Markt, Werft, Schiffen, Schmugglertunneln und einem weithin sichtbaren Leuchtturm.

### Ungefähre Größe

- etwa 160 bis 240 Blöcke entlang der Küste;
- etwa 80 bis 160 Blöcke landeinwärts beziehungsweise ins Wasser;
- Leuchtturm ungefähr 50 bis 80 Blöcke hoch.

### Geplante Module

- fester Lighthouse-/Harbor-Master-Anker;
- Hafenbecken, Piers und Dock-Segmente;
- Warehouses, Inn, Markt und Fischerhäuser;
- Werft, Kräne und Lagerflächen;
- Schiffe, Wracks und kleine Boote;
- Unterwassereingänge und Schmugglertunnel;
- Land-, Wasser- und Endcap-Varianten.

### Worldgen-Strategie

Hybride standortprüfende Jigsaw-Struktur. Ein eigener Java-`Structure`-Typ sucht nicht global, sondern bewertet am Rasterkandidaten mit festen Stichproben Land-/Wasseranteil, Meereshöhe und Küstenrichtung. Danach startet ein begrenztes Jigsaw-Layout an einem festen Hafenanker. Wasser- und Landpools bleiben getrennt.

### Biome und Terrain

Küstennahe Beach-/Ocean-Kombinationen. Ein einzelner Beach- oder Ocean-Tag genügt nicht; die Struktur braucht gleichzeitig tragfähiges Land und zusammenhängendes Wasser.

### Seltenheit

Selten.

### Besondere technische Herausforderungen

- zuverlässige Erkennung und Orientierung der Küstenlinie;
- Piers auf Meereshöhe, Gebäude auf Landhöhe;
- Schiffe ohne schwebende oder eingegrabene Platzierung;
- Flüssigkeitseinstellungen und Unterwassertunnel.

## 7. Mountain Fortress

### Grundidee

Eine vertikale Festung als Mischung aus Burg, Mountain Stronghold und Dungeon, sichtbar am Berg und teilweise tief in ihn eingebettet.

### Ungefähre Größe

- etwa 100 bis 180 Blöcke horizontal;
- etwa 80 bis 160 Blöcke vertikal;
- mehrere oberirdische und unterirdische Ebenen.

### Geplante Module

- Tor, Gatehouse, Mauern und Türme;
- Hof, Barracks, Great Hall und Forge;
- Prison, Storage und Commander Room;
- obere Festung und Aussichtsteile;
- Bergtunnel, Minenabschnitte und tiefer Treasure Room;
- Brücken, Treppen, Schächte und versiegelte Endcaps.

### Worldgen-Strategie

Hybride standortprüfende Jigsaw-Struktur. Ein eigener Java-`Structure`-Typ prüft Bergbiom, Mindesthöhe, lokales Relief, Hangrichtung und ausreichend massiven Untergrund. Der Startanker liegt an einer geeigneten Bergflanke; von dort wachsen getrennte `rigid`-Pools nach außen, oben und in den Berg. `dimension_padding` schützt Weltgrenzen.

### Biome und Terrain

Mountain-Biome und hohe, stark reliefierte Regionen. Flaches Gelände wird selbst bei passendem Biome abgelehnt.

### Seltenheit

Selten.

### Besondere technische Herausforderungen

- Bestimmung einer brauchbaren Hangrichtung;
- gleichzeitig sichtbare Außenfestung und eingebettete Innenräume;
- vertikale Connectoren und sichere Treppenführung;
- Vermeidung offener Tunnel an der Rückseite des Berges.

## 8. Lost Ruined City

### Grundidee

Die größte und seltenste Entdeckung der Mod: eine geplante Ruinenstadt mit Zentrum, Hauptachsen, Bezirken, Mauern, Tempeln, Monumenten, Aquädukten und Katakomben.

### Ungefähre Größe

- Zielbereich etwa 220 bis 320 Blöcke;
- zentraler Tempel als dominantes Landmark;
- zusätzliche unterirdische Stadt- und Katakombenbereiche.

### Geplante Module

- fester zentraler Tempel und Plaza;
- Hauptstraßenachsen und Stadttore;
- Mauer-, Turm- und Aquäduktsegmente;
- Wohn-, Monumental-, Garten- und Tempelbezirke;
- kleine und große Ruinenvarianten;
- Katakomben, unterirdische Wege und Treasure Chambers;
- eingestürzte Straßen und Bezirks-Endcaps.

### Worldgen-Strategie

Kontrollierte Hybrid-Makrostruktur. Ein endlicher Java-Layoutplan setzt Zentrum, Hauptstraßen, Grenzen und eine feste Maximalzahl von Bezirksankern. Jeder Bezirk darf intern einen kleinen, eigenen Jigsaw-Pool verwenden. Dadurch kann die Stadt die harte horizontale Grenze einer einzelnen Jigsaw-Struktur überschreiten, ohne rekursiv unendlich zu wachsen.

Eine kleinere erste Variante könnte innerhalb von 116 Blöcken Radius als einzelnes Jigsaw-System prototypisiert werden. Der endgültige Zielbereich erfordert voraussichtlich den Makroplan.

### Biome und Terrain

Das endgültige Terrain wird erst nach Factory-, Port- und Mountain-Erfahrungen gewählt. Kandidaten sind größere, moderat flache Oberflächen oder eine bewusst unterirdische/halb versunkene Variante. Das Terrain darf die erkennbare Stadtplanung nicht auflösen.

### Seltenheit

Sehr selten und seltener als Tropical Island.

### Besondere technische Herausforderungen

- globale Stadtplanung über mehr als 232 Blöcke;
- feste Obergrenze für Distrikte und Gesamtteile;
- Straßenkontinuität über Chunkgrenzen;
- zentrale Landmarke muss immer entstehen;
- Generierungszeit, Loot-Menge und Block-Entity-Zahl;
- Terrainübergang am Stadtrand ohne massive künstliche Wände.

