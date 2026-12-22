package net.spudacious5705.shops.lootcondition;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

import static net.spudacious5705.shops.SpudaciousShops.id;

public class ModLootConditions {
    public static final LootItemConditionType MATCHES_COLOUR =
            new LootItemConditionType(MatchingCushionColourCondition.CODEC);

    public static void registerLootConditions() {
        Registry.register(BuiltInRegistries.LOOT_CONDITION_TYPE, id("matches_colour"), MATCHES_COLOUR);
    }
}
