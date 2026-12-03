package com.valleydevteam.valleycraft.datagen;

import java.util.Set;
import java.util.stream.Stream;

import com.valleydevteam.valleycraft.content.ModBlocks;
import com.valleydevteam.valleycraft.content.block.AppleLeavesBlock;
import com.valleydevteam.valleycraft.content.block.ModCropBlock;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CaveVines;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.UniformContainerBase;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.BonusLevelTableCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class ValleyCraftBlockLoot extends BlockLootSubProvider {

    public ValleyCraftBlockLoot(Context output) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), output);
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return Stream.of(ModBlocks.values()).map(ModBlocks::get).toList();
    }

    @Override
    protected void generate() {
        genManualLoots();
        for (var modBlock : ModBlocks.values()) {
            var block = modBlock.get();
            var loot = modBlock.getLoot();
            switch (loot.type()) {
                case noLoot -> add(block, noDrop());
                case self -> dropSelf(block);
                case crop -> createCropDrops(loot.getBlock(0), loot.getItem(1));
                case cropSeed -> createCropDrops(loot.getBlock(0), loot.getItem(1), loot.getItem(2));
                case def -> {
                    if (modBlock.hasItem()) {
                        dropSelf(block);
                    } else {
                        add(block, noDrop());
                    }
                }
                default -> {}
            }
        }
    }

    protected void genManualLoots() {
        add(ModBlocks.apple_leaves.get(), block -> createAppleLeavesDrops(block, ModBlocks.apple_tree_sapling.get(), NORMAL_LEAVES_SAPLING_CHANCES));
    }

    protected void createCropDrops(Block block, ItemLike drop, ItemLike seeds) {
        LootItemCondition.Builder maxAge = MatchBlock.blockMatches(
                this.blocks, block, StatePropertiesPredicate.Builder.properties().hasProperty(ModCropBlock.AGE, 7)
        );
        add(block, createCropDrops(block, drop.asItem(), seeds.asItem(), maxAge));
    }

    protected void createCropDrops(Block block, ItemLike drop) {
        LootItemCondition.Builder maxAge = MatchBlock.blockMatches(
                this.blocks, block, StatePropertiesPredicate.Builder.properties().hasProperty(ModCropBlock.AGE, 7)
        );
        add(
                block,
                this.applyExplosionDecay(
                        block,
                        LootTable.lootTable()
                                .withPool(LootPool.lootPool().add(LootItem.lootTableItem(drop)))
                                .withPool(
                                        LootPool.lootPool()
                                                .when(maxAge)
                                                .add(
                                                        LootItem.lootTableItem(drop)
                                                                .apply(ApplyBonusCount.addBonusBinomialDistributionCount(this.enchantments.getOrThrow(Enchantments.FORTUNE), 0.5714286F, 3))
                                                )
                                )
                )
        );
    }

    protected LootTable.Builder createAppleLeavesDrops(Block original, Block sapling, float... saplingChances) {
        return createLeavesDrops(original, sapling, saplingChances)
                .withPool(
                        LootPool.lootPool()
                                .setRolls(ContextIntProviders.exactly(1))
                                .when(doesNotHaveShearsOrSilkTouch())
                                .add(LootItem.lootTableItem(Items.APPLE).apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2))))
                                .when(MatchBlock.blockMatches(this.blocks, original, StatePropertiesPredicate.Builder.properties().hasProperty(AppleLeavesBlock.APPLE, true)))
                );
    }

    private LootItemCondition.Builder hasShearsOrSilkTouch() {
        return new AnyOfCondition.Builder().or(this.hasShears()).or(this.hasSilkTouch());
    }

    private LootItemCondition.Builder doesNotHaveShearsOrSilkTouch() {
        return this.hasShearsOrSilkTouch().invert();
    }
}
