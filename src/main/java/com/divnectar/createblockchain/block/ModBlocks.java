package com.divnectar.createblockchain.block;

import com.divnectar.createblockchain.CreateBlockchain;
import com.divnectar.createblockchain.block.entity.CurrencyMinerBlockEntity;
import com.divnectar.createblockchain.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, CreateBlockchain.MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, CreateBlockchain.MODID);

    public static final RegistryObject<Block> CURRENCY_MINER = BLOCKS.register("currency_miner",
            () -> new CurrencyMinerBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(5.0f).requiresCorrectToolForDrops().noOcclusion()));

    public static final RegistryObject<BlockItem> CURRENCY_MINER_ITEM = ModItems.ITEMS.register("currency_miner",
            () -> new BlockItem(CURRENCY_MINER.get(), new Item.Properties()));

    public static final RegistryObject<BlockEntityType<CurrencyMinerBlockEntity>> CURRENCY_MINER_BE =
            BLOCK_ENTITIES.register("currency_miner_be", () ->
                    BlockEntityType.Builder.of(CurrencyMinerBlockEntity::new, CURRENCY_MINER.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
        BLOCK_ENTITIES.register(eventBus);
    }
}
