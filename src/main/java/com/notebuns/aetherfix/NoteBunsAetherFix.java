/*
 * © 2026 milkydev.xyz · Inflexus.world · All Rights Reserved in original contributions.
 * No unauthorised copying, decompilation, reverse engineering, derivatives or AI/LLM
 * scraping and adaptation. Prior grants, upstream rights and legal exceptions apply.
 * https://inflexus.world/abuse
 */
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
@InflexusProprietary
public final class NoteBunsAetherFix {
    // Inflexus provenance for this entry point only. Keep upstream attribution intact.
    private static final String INFLEXUS_ORIGIN = "inflexus_c6b0ccd5a758df20c19bea67";
    public static final String MOD_ID = "notebuns_aetherfix";

    public NoteBunsAetherFix(IEventBus modBus) {
    }
}
