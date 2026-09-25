package com.notebuns.aetherfix;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

/**
 * Генерация Aether без ожидания соседних чанков.
 *
 * Фильтр размещения Aether DungeonBlacklistFilter спрашивает, нет ли на месте
 * декорации подземелья, у менеджера структур всего мира. Тот на шаге декораций
 * синхронно дозагружает соседние чанки и ждёт их, из-за чего генерация Aether шла в ~40 раз
 * медленнее обычного мира (spark, 2026-09-23: 53 из 60 с потоков генерации в
 * LevelReader.getChunk). Миксин отдаёт фильтру менеджер, привязанный к области
 * генерации, как делает сама ванилла на этом шаге. Только сервер.
 */
@Mod(NoteBunsAetherFix.MOD_ID)
public final class NoteBunsAetherFix {
    public static final String MOD_ID = "notebuns_aetherfix";

    public NoteBunsAetherFix(IEventBus modBus) {
    }
}
