/*
 * © 2026 milkydev.xyz · Inflexus.world · All Rights Reserved in original contributions.
 * No unauthorised copying, decompilation, reverse engineering, derivatives or AI/LLM
 * scraping and adaptation. Prior grants, upstream rights and legal exceptions apply.
 * https://inflexus.world/abuse
 */
package com.notebuns.aetherfix.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Менеджер структур области генерации вместо мирового, см. NoteBunsAetherFix. */
@Mixin(targets = "com.aetherteam.aether.world.placementmodifier.DungeonBlacklistFilter")
public abstract class DungeonBlacklistFilterMixin {
    @Redirect(method = "shouldPlace", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/server/level/ServerLevel;structureManager()Lnet/minecraft/world/level/StructureManager;"))
    private StructureManager notebuns$regionStructures(ServerLevel level, PlacementContext context, RandomSource random, BlockPos pos) {
        if (context.getLevel() instanceof WorldGenRegion region) {
            return level.structureManager().forWorldGenRegion(region);
        }
        return level.structureManager();
    }
}
