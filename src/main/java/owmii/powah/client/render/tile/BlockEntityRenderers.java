package owmii.powah.client.render.tile;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import owmii.powah.Powah;
import owmii.powah.block.Tiles;

public class BlockEntityRenderers {
    private static final DependentDeferredRegister.BlockEntityRenderers DR = DependentDeferredRegister.createBlockEntityRenderers(Powah.MOD_ID);

    static {
        DR.registerRenderer(Tiles.CABLE, CableRenderer::new);
        DR.registerRenderer(Tiles.ENERGIZING_ORB, EnergizingOrbRenderer::new);
        DR.registerRenderer(Tiles.ENERGIZING_ROD, EnergizingRodRenderer::new);
        DR.registerRenderer(Tiles.FURNATOR, FurnatorRenderer::new);
        DR.registerRenderer(Tiles.MAGMATOR, MagmatorRenderer::new);
        DR.registerRenderer(Tiles.REACTOR, ReactorRenderer::new);
        DR.registerRenderer(Tiles.REACTOR_PART, ReactorPartRenderer::new);
    }

    public static void register(IEventBus modEventBus) {
        DR.register(modEventBus);
    }
}
