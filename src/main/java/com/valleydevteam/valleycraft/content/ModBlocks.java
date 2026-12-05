package com.valleydevteam.valleycraft.content;

import com.valleydevteam.valleycraft.ValleyCraft;
import com.valleydevteam.valleycraft.content.block.*;
import com.valleydevteam.valleycraft.content.worldgen.ModTreeGrowers;
import com.valleydevteam.valleycraft.util.IdProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

import static com.valleydevteam.valleycraft.content.MoreBlocks.*;

public enum ModBlocks implements IdProvider, ItemLike {
    small_acacia_sapling(ModelType.customBlock, BlockLoot.def(), p -> new SmallSaplingBlock(() -> Blocks.ACACIA_SAPLING, p), SmallSaplingBlock::defaultProps, item()),
    small_birch_sapling(ModelType.customBlock, BlockLoot.def(), p -> new SmallSaplingBlock(() -> Blocks.BIRCH_SAPLING, p), SmallSaplingBlock::defaultProps, item()),
    small_oak_sapling(ModelType.customBlock, BlockLoot.def(), p -> new SmallSaplingBlock(() -> Blocks.OAK_SAPLING, p), SmallSaplingBlock::defaultProps, item()),
    small_dark_oak_sapling(ModelType.customBlock, BlockLoot.def(), p -> new SmallSaplingBlock(() -> Blocks.DARK_OAK_SAPLING, p), SmallSaplingBlock::defaultProps, item()),
    small_spruce_sapling(ModelType.customBlock, BlockLoot.def(), p -> new SmallSaplingBlock(() -> Blocks.SPRUCE_SAPLING, p), SmallSaplingBlock::defaultProps, item()),
    brown_mushroom_grow_lamp(ModelType.bothCustom, BlockLoot.def(), BigMushroomBlock::new, () -> BigMushroomBlock.defaultProps().lightLevel(s -> 14).mapColor(MapColor.DIRT), item()),
    ancient_camera(ModelType.bothCustom, BlockLoot.def(), CameraDisplayedBlock::new, CameraDisplayedBlock::defaultProps, item()),
    candle_bottle(ModelType.bothCustom, BlockLoot.def(), CandleBottleBlock::new, CandleBottleBlock::defaultProps, item()),
    clam(ModelType.customBlock, BlockLoot.def(), ClamBlock::new, ClamBlock::defaultProps, item()),
    rope_horizontal(ModelType.bothCustom, BlockLoot.def(), RopeHorizontalBlock::new, AbstractRopeBlock::defaultProps),
    rope_vertical(ModelType.bothCustom, BlockLoot.def(), RopeVerticalBlock::new, AbstractRopeBlock::defaultProps),
    dead_lantern(ModelType.dataGen, BlockLoot.def(), LanternBlock::new, DefaultBlockProps::lantern, item()),
    glowberry_lantern(ModelType.dataGen, BlockLoot.def(), LanternBlock::new, () -> DefaultBlockProps.lantern().lightLevel(s -> 15), item()),
    glowsquid_ink_lantern(ModelType.dataGen, BlockLoot.def(), LanternBlock::new, () -> DefaultBlockProps.lantern().lightLevel(s -> 15), item()),
    blue_anemone(ModelType.cross, BlockLoot.def(), AnemoneBlock::new, () -> AnemoneBlock.defaultProps().mapColor(MapColor.COLOR_BLUE), item()),
    green_anemone(ModelType.cross, BlockLoot.def(), AnemoneBlock::new, () -> AnemoneBlock.defaultProps().mapColor(MapColor.COLOR_LIGHT_GREEN), item()),
    red_anemone(ModelType.cross, BlockLoot.def(), AnemoneBlock::new, () -> AnemoneBlock.defaultProps().mapColor(MapColor.NETHER), item()),
    pink_anemone(ModelType.cross, BlockLoot.def(), AnemoneBlock::new, () -> AnemoneBlock.defaultProps().mapColor(MapColor.COLOR_PINK), item()),
    yellow_anemone(ModelType.cross, BlockLoot.def(), AnemoneBlock::new, () -> AnemoneBlock.defaultProps().mapColor(MapColor.GOLD), item()),
    cobblestone_rock_pile(ModelType.customBlock, BlockLoot.def(), RockPileBlock::new, RockPileBlock::defaultProps, item()),
    deepslate_rock_pile(ModelType.customBlock, BlockLoot.def(), RockPileBlock::new, RockPileBlock::defaultProps, item()),
    dripstone_rock_pile(ModelType.customBlock, BlockLoot.def(), RockPileBlock::new, RockPileBlock::defaultProps, item()),
    endstone_rock_pile(ModelType.customBlock, BlockLoot.def(), RockPileBlock::new, RockPileBlock::defaultProps, item()),
    netherrack_rock_pile(ModelType.customBlock, BlockLoot.def(), RockPileBlock::new, RockPileBlock::defaultProps, item()),
    algae(ModelType.bothCustom, BlockLoot.def(), AlgaeBlock::new, AlgaeBlock::defaultProps),
    cave_root(ModelType.manual, BlockLoot.crop(() -> get("cave_root").get(), () -> ModItems.cave_root), p -> new MultiCropBlock(p, () -> ModItems.cave_root), ModCropBlock::defaultProps),
    fire_pepper(ModelType.manual, BlockLoot.cropSeed(() -> get("fire_pepper").get(), () -> ModItems.fire_pepper, () -> ModItems.fire_pepper_seeds), p -> new MultiCropBlock(p, () -> ModItems.fire_pepper_seeds), ModCropBlock::defaultProps),
    miners_lettuce(ModelType.manual, BlockLoot.crop(() -> get("miners_lettuce").get(), () -> ModItems.miners_lettuce), p -> new MultiCropBlock(p, () -> ModItems.miners_lettuce), ModCropBlock::defaultProps),
    rice(ModelType.manual, BlockLoot.cropSeed(() -> get("rice").get(), () -> ModItems.rice, () -> ModItems.rice_seeds), p -> new MultiCropBlock(p, () -> ModItems.rice_seeds), ModCropBlock::defaultProps),
    urn(ModelType.bothCustom, BlockLoot.def(), UrnBlock::new, UrnBlock::defaultProps, item()),
    apple_leaves(ModelType.bothCustom, BlockLoot.manual(), AppleLeavesBlock::new, () -> leavesProps(SoundType.GRASS), item()),
    applewood_planks(ModelType.manual, BlockLoot.def(), Block::new, () -> copy(Blocks.OAK_PLANKS), () -> itemProps().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)),
    apple_tree_sapling(ModelType.cross, BlockLoot.def(), p -> new SaplingBlock(ModTreeGrowers.apple_tree_grower, p), MoreBlocks::saplingProps, item()),
    applewood_log(ModelType.manual, BlockLoot.def(), RotatedPillarBlock::new, () -> copy(Blocks.OAK_LOG), () -> itemProps().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)),
    applewood_wood(ModelType.manual, BlockLoot.def(), RotatedPillarBlock::new, () -> copy(Blocks.OAK_WOOD), () -> itemProps().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)),
    applewood_slab(ModelType.manual, BlockLoot.def(), SlabBlock::new, () -> slab(applewood_planks.get()), () -> itemProps().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_SLABS)),
    applewood_stairs(ModelType.manual, BlockLoot.def(), stair(applewood_planks), () -> stairProps(applewood_planks.get()), () -> itemProps().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)),
    stripped_applewood_log(ModelType.manual, BlockLoot.def(), RotatedPillarBlock::new, () -> copy(Blocks.STRIPPED_OAK_LOG), () -> itemProps().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)),
    stripped_applewood_wood(ModelType.manual, BlockLoot.def(), RotatedPillarBlock::new, () -> copy(Blocks.STRIPPED_OAK_WOOD), () -> itemProps().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)),
    applewood_button(ModelType.manual, BlockLoot.def(), p -> new ButtonBlock(ModBlockSetTypes.APPLEWOOD, 30, p), () -> copy(Blocks.OAK_BUTTON), () -> itemProps().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_EXTRA_SMALL)),
    applewood_fence(ModelType.manual, BlockLoot.def(), FenceBlock::new, () -> copy(Blocks.OAK_FENCE), () -> itemProps().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)),
    applewood_fence_gate(ModelType.manual, BlockLoot.def(), p -> new FenceGateBlock(ModWoodTypes.APPLEWOOD, p), () -> copy(Blocks.OAK_FENCE_GATE), () -> itemProps().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)),
    applewood_door(ModelType.manual, BlockLoot.def(), p -> new DoorBlock(ModBlockSetTypes.APPLEWOOD, p), () -> copy(Blocks.OAK_DOOR), () -> itemProps().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_LARGE)),
    applewood_trapdoor(ModelType.manual, BlockLoot.def(), p -> new TrapDoorBlock(ModBlockSetTypes.APPLEWOOD, p), () -> copy(Blocks.OAK_TRAPDOOR), () -> itemProps().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)),
    applewood_pressure_plate(ModelType.manual, BlockLoot.def(), p -> new PressurePlateBlock(ModBlockSetTypes.APPLEWOOD, p), () -> copy(Blocks.OAK_PRESSURE_PLATE), () -> itemProps().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)),
    lesser_divine_oak_log(ModelType.bothCustom, BlockLoot.def(), RotatedPillarBlock::new, () -> copy(Blocks.OAK_LOG), () -> itemProps().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)),
    depleted_conduit(ModelType.bothCustom, BlockLoot.def(), DepletedConduitBlock::new, DepletedConduitBlock::defaultProps, item())
    ;

    ModBlocks(ModelType model, BlockLoot loot, Function<BlockBehaviour.Properties, Block> blockFun) {
        this(model, loot, blockFun, null, null);
    }

    ModBlocks(ModelType model, BlockLoot loot, Function<BlockBehaviour.Properties, Block> blockFun, Supplier<BlockBehaviour.Properties> blockPropsSub) {
        this(model, loot, blockFun, blockPropsSub, null);
    }


    ModBlocks(ModelType model, BlockLoot loot, Function<BlockBehaviour.Properties, Block> blockFun, Supplier<BlockBehaviour.Properties> blockPropsSub, Supplier<Item.Properties> itemPropsSub) {
        this.model = model;
        this.id = ValleyCraft.makeId(name());
        this.loot = loot;
        this.blockFun = blockFun;
        this.blockPropsSub = blockPropsSub;
        this.itemPropsSub = itemPropsSub;
    }

    private static final HashMap<String, DeferredBlock<Block>> blockMap = new HashMap<>();

    public static void init(DeferredRegister.Blocks blocks, DeferredRegister.Items items) {
        for (var block : values()) {
            block.load(blocks, items);
        }
    }

    private void load(DeferredRegister.Blocks blocks, DeferredRegister.Items items) {
        block = blocks.registerBlock(name(), blockFun, blockPropsSub == null ? BlockBehaviour.Properties::of : blockPropsSub);
        blockMap.put(name(), block);
        if (itemPropsSub != null) {
            item = items.registerSimpleBlockItem(name(), block, itemPropsSub);
        }
    }

    public static DeferredBlock<Block> get(String name) {
        return Objects.requireNonNull(blockMap.get(name));
    }

    public final ModelType model;

    private DeferredBlock<Block> block;
    private @Nullable DeferredItem<BlockItem> item;
    private final Identifier id;
    private final BlockLoot loot;
    private final Function<BlockBehaviour.Properties, ? extends Block> blockFun;
    private final @Nullable Supplier<BlockBehaviour.Properties> blockPropsSub;
    private final @Nullable Supplier<Item.Properties> itemPropsSub;

    public Block get() {
        return block.get();
    }

    public DeferredBlock<Block> getBlock() {
        return block;
    }

    public DeferredItem<? extends Item> getItem() {
        return item == null ? ModItems.get(BuiltInRegistries.ITEM.getKey(asItem()).getPath()) : item;
    }

    @Override
    public Identifier getId() {
        return id;
    }

    @Override
    public Item asItem() {
        return block.asItem();
    }

    public ItemStack defaultStack() {
        return asItem().getDefaultInstance();
    }

    public BlockState defaultState() {
        return get().defaultBlockState();
    }

    public boolean blockAutoGen() {
        return model.autoGenBlock();
    }

    public boolean itemAutoGen() {
        return model.autoGenItem();
    }

    public boolean blockDataGen() {
        return model.dataGenBlock();
    }

    public boolean itemDataGen() {
        return model.dataGenItem();
    }

    public boolean hasItem() {
        return asItem() != null;
    }

    public BlockLoot getLoot() {
        return loot;
    }

    public ResourceKey<Block> getBlockRK() {
        return block.key();
    }

    public ResourceKey<Item> getItemRK() {
        return BuiltInRegistries.ITEM.getResourceKey(block.asItem()).orElseThrow();
    }
}
