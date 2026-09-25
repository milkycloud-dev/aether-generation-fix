<p align="center"><img src="assets/icon.png" width="128" height="128" alt="Aether Generation Fix icon"></p>

<h1 align="center">Aether Generation Fix</h1>

<p align="center">NeoForge 1.21.1 mixin mod that removes synchronous neighbour chunk loads from The Aether's dungeon filter, which made Aether world generation about 40 times slower than the overworld.</p>

<p align="center">
  <a href="https://github.com/milkycloud-dev/aether-generation-fix/actions/workflows/build.yml"><img src="https://github.com/milkycloud-dev/aether-generation-fix/actions/workflows/build.yml/badge.svg" alt="Build"></a>
  <a href="https://github.com/milkycloud-dev/aether-generation-fix/releases/latest"><img src="https://img.shields.io/github/v/release/milkycloud-dev/aether-generation-fix" alt="Release"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-proprietary-lightgrey" alt="License: proprietary"></a>
</p>

<p align="center"><a href="#english">English</a> | <a href="#русский">Русский</a></p>

<a id="english"></a>

## English

### Status

The same fix is part of [Hybrid Server Toolkit](https://github.com/milkycloud-dev/hybrid-server-toolkit), which replaced this mod on the server it was written for. Use this jar if you want only the Aether fix. Do not install both: two redirects on the same call would fail mixin application.

### Overview

The Aether places some decorations through a `DungeonBlacklistFilter` that checks whether a dungeon structure occupies the spot. It asks `ServerLevel.structureManager()`, the manager of the whole world. During the decoration step of generation that manager may need neighbouring chunks and loads them synchronously, so generation threads spend most of their time waiting. A spark profile taken during Aether pregeneration showed 53 of 60 seconds of generation thread time inside `LevelReader.getChunk`.

Vanilla features at that step use a structure manager bound to the `WorldGenRegion` being generated. The mod redirects the filter's call to `structureManager().forWorldGenRegion(region)` whenever the placement context is a generation region, and leaves every other call unchanged. Dungeon checks give the same answers; they just stop waiting for chunks outside the region.

### Requirements

- Minecraft 1.21.1, NeoForge 21.1 or a NeoForge-based hybrid core
- The Aether for 1.21.1 (optional dependency; without it the mixin does not apply and the mod idles)
- Java 21

### Installation

Download `aether-generation-fix-<version>.jar` from [Releases](https://github.com/milkycloud-dev/aether-generation-fix/releases) and put it into `mods/` on the server. There is no configuration and nothing to see in game except faster Aether generation and pregeneration.

### Releases

Every tag `v*` is built by GitHub Actions from this source and published in [Releases](../../releases). The build log of each release is public, so every jar can be traced to its commit.

### Known limitations

- Written against the Aether class `com.aetherteam.aether.world.placementmodifier.DungeonBlacklistFilter`. If the Aether renames it or its `shouldPlace` method, the mixin is skipped (the config is not required) and generation is slow again.
- The 40x figure is from one server and one modpack. The gain depends on how many Aether decorations use the filter.

### License

Proprietary, all rights reserved. Official release binaries may be run unmodified on servers you operate. Copying, modifying or redistributing the code or the binaries requires written permission. Full terms: [LICENSE](LICENSE).

<a id="русский"></a>

## Русский

### Статус

Та же правка входит в [Hybrid Server Toolkit](https://github.com/milkycloud-dev/hybrid-server-toolkit), который заменил этот мод на сервере, для которого он писался. Этот jar нужен, если хочется только правку Aether. Ставить оба нельзя: два перенаправления одного вызова не дадут миксинам примениться.

### Обзор

The Aether ставит часть декораций через фильтр `DungeonBlacklistFilter`, который проверяет, не занято ли место подземельем. Он спрашивает `ServerLevel.structureManager()`, менеджер структур всего мира. На шаге декораций этому менеджеру могут понадобиться соседние чанки, и он грузит их синхронно, так что потоки генерации почти всё время ждут. Профиль spark во время прегенерации Aether показал 53 секунды из 60 времени потоков генерации внутри `LevelReader.getChunk`.

Ванильные декорации на этом шаге пользуются менеджером структур, привязанным к генерируемой области `WorldGenRegion`. Мод перенаправляет вызов фильтра на `structureManager().forWorldGenRegion(region)`, когда контекст размещения это область генерации, и не трогает остальные вызовы. Проверка подземелий отвечает так же, просто перестаёт ждать чанки за пределами области.

### Требования

- Minecraft 1.21.1, NeoForge 21.1 или гибридное ядро на NeoForge
- The Aether для 1.21.1 (необязательная зависимость; без него миксин не применяется и мод бездействует)
- Java 21

### Установка

Скачать `aether-generation-fix-<версия>.jar` из [Releases](https://github.com/milkycloud-dev/aether-generation-fix/releases) и положить в `mods/` на сервере. Настроек нет, в игре заметна только более быстрая генерация и прегенерация Aether.

### Релизы

Каждый тег `v*` собирается из этих исходников в GitHub Actions и публикуется в [Releases](../../releases). Лог сборки каждого релиза открыт, так что любой jar можно сверить с его коммитом.

### Известные ограничения

- Написан под класс Aether `com.aetherteam.aether.world.placementmodifier.DungeonBlacklistFilter`. Если Aether переименует его или метод `shouldPlace`, миксин пропускается (конфиг необязательный), и генерация снова станет медленной.
- Цифра «в 40 раз» получена на одном сервере и одной сборке модов. Выигрыш зависит от того, сколько декораций Aether проходит через этот фильтр.

### Лицензия

Проприетарная, все права защищены. Официальные сборки из релизов можно запускать без изменений на своих серверах. Копировать, изменять и распространять код или сборки можно только с письменного разрешения. Полный текст: [LICENSE](LICENSE).
