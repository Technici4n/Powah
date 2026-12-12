package owmii.powah.data;

import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockItemTagId;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import owmii.powah.Powah;

public class ITags {
    /**
     * Tags that exist for both blocks and items with the same contents.
     */
    public static class BlockItems {
        // Remove non-dry ice if Forge handles them in the future
        public static final BlockItemTagId ICES = tag("ices");
        public static final BlockItemTagId ICES_ICE = tag("ices/ice");
        public static final BlockItemTagId ICES_PACKED = tag("ices/packed");
        public static final BlockItemTagId ICES_BLUE = tag("ices/blue");
        public static final BlockItemTagId ICES_DRY = tag("ices/dry");
        public static final BlockItemTagId URANINITE_ORE = tag("ores/uraninite");
        public static final BlockItemTagId URANINITE_ORE_REGULAR = tag("ores/uraninite_regular");
        public static final BlockItemTagId URANINITE_ORE_DENSE = tag("ores/uraninite_dense");
        public static final BlockItemTagId URANINITE_ORE_POOR = tag("ores/uraninite_poor");
        public static final BlockItemTagId URANINITE_BLOCK = tag("storage_blocks/uraninite");

        public static final BlockItemTagId ENERGY_CELLS = powah("energy_cells");
        public static final BlockItemTagId ENDER_CELLS = powah("ender_cells");
        public static final BlockItemTagId ENERGY_CABLES = powah("energy_cables");
        public static final BlockItemTagId ENDER_GATES = powah("ender_gates");
        public static final BlockItemTagId ENERGIZING_RODS = powah("energizing_rods");
        public static final BlockItemTagId FURNATORS = powah("furnators");
        public static final BlockItemTagId MAGMATORS = powah("magmators");
        public static final BlockItemTagId THERMO_GENERATORS = powah("thermo_generators");
        public static final BlockItemTagId SOLAR_PANELS = powah("solar_panels");
        public static final BlockItemTagId REACTORS = powah("reactors");
        public static final BlockItemTagId PLAYER_TRANSMITTERS = powah("player_transmitters");
        public static final BlockItemTagId ENERGY_HOPPERS = powah("energy_hoppers");
        public static final BlockItemTagId ENERGY_DISCHARGERS = powah("energy_dischargers");

        private static BlockItemTagId tag(String name) {
            return BlockItemTagId.create(Identifier.fromNamespaceAndPath("c", name), Identifier.fromNamespaceAndPath("c", name));
        }

        private static BlockItemTagId powah(String name) {
            return BlockItemTagId.create(Powah.id(name), Powah.id(name));
        }
    }

    public static class Blocks {
        public static final TagKey<Block> ICES = BlockItems.ICES.block();
        public static final TagKey<Block> ICES_ICE = BlockItems.ICES_ICE.block();
        public static final TagKey<Block> ICES_PACKED = BlockItems.ICES_PACKED.block();
        public static final TagKey<Block> ICES_BLUE = BlockItems.ICES_BLUE.block();
        public static final TagKey<Block> ICES_DRY = BlockItems.ICES_DRY.block();
        public static final TagKey<Block> URANINITE_ORE = BlockItems.URANINITE_ORE.block();
        public static final TagKey<Block> URANINITE_ORE_REGULAR = BlockItems.URANINITE_ORE_REGULAR.block();
        public static final TagKey<Block> URANINITE_ORE_DENSE = BlockItems.URANINITE_ORE_DENSE.block();
        public static final TagKey<Block> URANINITE_ORE_POOR = BlockItems.URANINITE_ORE_POOR.block();
        public static final TagKey<Block> URANINITE_BLOCK = BlockItems.URANINITE_BLOCK.block();

        public static final TagKey<Block> ENERGY_CELLS = BlockItems.ENERGY_CELLS.block();
        public static final TagKey<Block> ENDER_CELLS = BlockItems.ENDER_CELLS.block();
        public static final TagKey<Block> ENERGY_CABLES = BlockItems.ENERGY_CABLES.block();
        public static final TagKey<Block> ENDER_GATES = BlockItems.ENDER_GATES.block();
        public static final TagKey<Block> ENERGIZING_RODS = BlockItems.ENERGIZING_RODS.block();
        public static final TagKey<Block> FURNATORS = BlockItems.FURNATORS.block();
        public static final TagKey<Block> MAGMATORS = BlockItems.MAGMATORS.block();
        public static final TagKey<Block> THERMO_GENERATORS = BlockItems.THERMO_GENERATORS.block();
        public static final TagKey<Block> SOLAR_PANELS = BlockItems.SOLAR_PANELS.block();
        public static final TagKey<Block> REACTORS = BlockItems.REACTORS.block();
        public static final TagKey<Block> PLAYER_TRANSMITTERS = BlockItems.PLAYER_TRANSMITTERS.block();
        public static final TagKey<Block> ENERGY_HOPPERS = BlockItems.ENERGY_HOPPERS.block();
        public static final TagKey<Block> ENERGY_DISCHARGERS = BlockItems.ENERGY_DISCHARGERS.block();
    }

    public static class Items {
        public static final TagKey<Item> ICES = BlockItems.ICES.item();
        public static final TagKey<Item> ICES_ICE = BlockItems.ICES_ICE.item();
        public static final TagKey<Item> ICES_PACKED = BlockItems.ICES_PACKED.item();
        public static final TagKey<Item> ICES_BLUE = BlockItems.ICES_BLUE.item();
        public static final TagKey<Item> ICES_DRY = BlockItems.ICES_DRY.item();
        public static final TagKey<Item> URANINITE_ORE = BlockItems.URANINITE_ORE.item();
        public static final TagKey<Item> URANINITE_ORE_REGULAR = BlockItems.URANINITE_ORE_REGULAR.item();
        public static final TagKey<Item> URANINITE_ORE_DENSE = BlockItems.URANINITE_ORE_DENSE.item();
        public static final TagKey<Item> URANINITE_ORE_POOR = BlockItems.URANINITE_ORE_POOR.item();
        public static final TagKey<Item> URANINITE_BLOCK = BlockItems.URANINITE_BLOCK.item();

        public static final TagKey<Item> ENERGY_CELLS = BlockItems.ENERGY_CELLS.item();
        public static final TagKey<Item> ENDER_CELLS = BlockItems.ENDER_CELLS.item();
        public static final TagKey<Item> ENERGY_CABLES = BlockItems.ENERGY_CABLES.item();
        public static final TagKey<Item> ENDER_GATES = BlockItems.ENDER_GATES.item();
        public static final TagKey<Item> ENERGIZING_RODS = BlockItems.ENERGIZING_RODS.item();
        public static final TagKey<Item> FURNATORS = BlockItems.FURNATORS.item();
        public static final TagKey<Item> MAGMATORS = BlockItems.MAGMATORS.item();
        public static final TagKey<Item> THERMO_GENERATORS = BlockItems.THERMO_GENERATORS.item();
        public static final TagKey<Item> SOLAR_PANELS = BlockItems.SOLAR_PANELS.item();
        public static final TagKey<Item> REACTORS = BlockItems.REACTORS.item();
        public static final TagKey<Item> PLAYER_TRANSMITTERS = BlockItems.PLAYER_TRANSMITTERS.item();
        public static final TagKey<Item> ENERGY_HOPPERS = BlockItems.ENERGY_HOPPERS.item();
        public static final TagKey<Item> ENERGY_DISCHARGERS = BlockItems.ENERGY_DISCHARGERS.item();

        public static final TagKey<Item> URANINITE_RAW = tag("raw_materials/uraninite");
        public static final TagKey<Item> URANIUM_INGOTS = tag("ingots/uranium");
        public static final TagKey<Item> WRENCHES = tag("tools/wrench");
        public static final TagKey<Item> QUARTZ_BLOCKS = tag("storage_blocks/quartz");

        private static TagKey<Item> tag(String name) {
            return ItemTags.create(Identifier.fromNamespaceAndPath("c", name));
        }
    }
}
