package owmii.powah.data;

import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BlockItemTagsProvider;
import net.minecraft.references.BlockItemId;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockItemTagId;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.neoforged.neoforge.registries.DeferredBlock;
import owmii.powah.Powah;
import owmii.powah.block.Blcks;
import owmii.powah.item.Itms;
import owmii.powah.lib.registry.TieredBlockReg;

public class TagsProvider {
    /**
     * Tags whose contents are shared between blocks and their items.
     */
    private static class BlockItems extends BlockItemTagsProvider {
        BlockItems(Function<BlockItemTagId, CombinedAppender> tagSupplier) {
            super(tagSupplier);
        }

        @Override
        protected void run() {
            // Remove non-dry ice if Forge handles them in the future
            tag(ITags.BlockItems.ICES).addTag(ITags.BlockItems.ICES_ICE).addTag(ITags.BlockItems.ICES_PACKED).addTag(ITags.BlockItems.ICES_BLUE);
            tag(ITags.BlockItems.ICES_ICE).add(BlockItemIds.ICE);
            tag(ITags.BlockItems.ICES_PACKED).add(BlockItemIds.PACKED_ICE);
            tag(ITags.BlockItems.ICES_BLUE).add(BlockItemIds.BLUE_ICE);
            tag(ITags.BlockItems.ICES).addTag(ITags.BlockItems.ICES_DRY);
            tag(ITags.BlockItems.ICES_DRY).add(id(Blcks.DRY_ICE));

            tag(ITags.BlockItems.URANINITE_ORE).add(id(Blcks.URANINITE_ORE), id(Blcks.URANINITE_ORE_POOR), id(Blcks.URANINITE_ORE_DENSE));
            tag(ITags.BlockItems.URANINITE_ORE).add(id(Blcks.DEEPSLATE_URANINITE_ORE), id(Blcks.DEEPSLATE_URANINITE_ORE_POOR),
                    id(Blcks.DEEPSLATE_URANINITE_ORE_DENSE));
            tag(Tags.BlockItems.ORES).addTag(ITags.BlockItems.URANINITE_ORE);

            tag(ITags.BlockItems.URANINITE_ORE_REGULAR).add(id(Blcks.URANINITE_ORE), id(Blcks.DEEPSLATE_URANINITE_ORE));
            tag(Tags.BlockItems.ORES).addTag(ITags.BlockItems.URANINITE_ORE_REGULAR);

            tag(ITags.BlockItems.URANINITE_ORE_POOR).add(id(Blcks.URANINITE_ORE_POOR), id(Blcks.DEEPSLATE_URANINITE_ORE_POOR));
            tag(Tags.BlockItems.ORES).addTag(ITags.BlockItems.URANINITE_ORE_POOR);

            tag(ITags.BlockItems.URANINITE_ORE_DENSE).add(id(Blcks.URANINITE_ORE_DENSE), id(Blcks.DEEPSLATE_URANINITE_ORE_DENSE));
            tag(Tags.BlockItems.ORES).addTag(ITags.BlockItems.URANINITE_ORE_DENSE);

            tag(Tags.BlockItems.ORES_IN_GROUND_DEEPSLATE).add(id(Blcks.DEEPSLATE_URANINITE_ORE), id(Blcks.DEEPSLATE_URANINITE_ORE_DENSE),
                    id(Blcks.DEEPSLATE_URANINITE_ORE_POOR));
            tag(Tags.BlockItems.ORES_IN_GROUND_STONE).add(id(Blcks.URANINITE_ORE), id(Blcks.URANINITE_ORE_DENSE), id(Blcks.URANINITE_ORE_POOR));

            tag(Tags.BlockItems.STORAGE_BLOCKS).add(id(Blcks.URANINITE));
            tag(ITags.BlockItems.URANINITE_BLOCK).add(id(Blcks.URANINITE));

            varReg(ITags.BlockItems.ENERGY_CELLS, Blcks.ENERGY_CELL);
            varReg(ITags.BlockItems.ENDER_CELLS, Blcks.ENDER_CELL);
            varReg(ITags.BlockItems.ENERGY_CABLES, Blcks.ENERGY_CABLE);
            varReg(ITags.BlockItems.ENDER_GATES, Blcks.ENDER_GATE);
            varReg(ITags.BlockItems.ENERGIZING_RODS, Blcks.ENERGIZING_ROD);
            varReg(ITags.BlockItems.FURNATORS, Blcks.FURNATOR);
            varReg(ITags.BlockItems.MAGMATORS, Blcks.MAGMATOR);
            varReg(ITags.BlockItems.THERMO_GENERATORS, Blcks.THERMO_GENERATOR);
            varReg(ITags.BlockItems.SOLAR_PANELS, Blcks.SOLAR_PANEL);
            varReg(ITags.BlockItems.REACTORS, Blcks.REACTOR);
            varReg(ITags.BlockItems.PLAYER_TRANSMITTERS, Blcks.PLAYER_TRANSMITTER);
            varReg(ITags.BlockItems.ENERGY_HOPPERS, Blcks.ENERGY_HOPPER);
            varReg(ITags.BlockItems.ENERGY_DISCHARGERS, Blcks.ENERGY_DISCHARGER);
        }

        private void varReg(BlockItemTagId tag, TieredBlockReg tieredBlock) {
            tag(tag).addAll(tieredBlock.getAllResourceKeys().stream().map(BlockItems::id));
        }

        private static BlockItemId id(DeferredBlock<?> block) {
            return id(block.key());
        }

        private static BlockItemId id(ResourceKey<Block> blockKey) {
            return new BlockItemId(blockKey, ResourceKey.create(Registries.ITEM, blockKey.identifier()));
        }
    }

    public static class Blocks extends BlockTagsProvider {
        public Blocks(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
            super(output, lookupProvider, Powah.MOD_ID);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            new BlockItems(tagId -> BlockItemTagsProvider.wrapForBlocks(this.tag(tagId.block()))).run();

            // All of our blocks are mineable with a pickaxe
            for (var block : BuiltInRegistries.BLOCK) {
                if (BuiltInRegistries.BLOCK.getKey(block).getNamespace().equals(Powah.MOD_ID)) {
                    tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow());
                }
            }
            // However the uraninite ores require at least an iron pickaxe
            tag(BlockTags.NEEDS_IRON_TOOL).addTag(ITags.Blocks.URANINITE_ORE);
        }
    }

    public static class Items extends ItemTagsProvider {
        public Items(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
            super(output, lookupProvider, Powah.MOD_ID);
        }

        @Override
        protected void addTags(HolderLookup.Provider arg) {
            new BlockItems(tagId -> BlockItemTagsProvider.wrapForItems(this.tag(tagId.item()))).run();

            tag(ITags.Items.URANINITE_RAW).add(Itms.URANINITE_RAW.key());
            tag(Tags.Items.RAW_MATERIALS).addTag(ITags.Items.URANINITE_RAW);

            tag(Tags.Items.INGOTS).add(Itms.ENERGIZED_STEEL.key());
            tag(Tags.Items.GEMS).add(Itms.BLAZING_CRYSTAL.key(), Itms.NIOTIC_CRYSTAL.key(), Itms.SPIRITED_CRYSTAL.key(),
                    Itms.NITRO_CRYSTAL.key());

            tag(ITags.Items.WRENCHES).add(Itms.WRENCH.key());

            tag(ITags.Items.QUARTZ_BLOCKS).add(BlockItemIds.QUARTZ_BLOCK.item());

            tag(ItemTags.BOOKSHELF_BOOKS).add(Itms.BOOK.key());
        }
    }
}
