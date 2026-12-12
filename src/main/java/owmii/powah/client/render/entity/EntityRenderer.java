package owmii.powah.client.render.entity;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import owmii.powah.Powah;
import owmii.powah.entity.Entities;

public class EntityRenderer {
    private static final DependentDeferredRegister.EntityRenderers DR = DependentDeferredRegister.createEntityRenderers(Powah.MOD_ID);

    static {
        DR.registerRenderer(Entities.CHARGED_SNOWBALL, ThrownItemRenderer::new);
    }

    public static void register(IEventBus modEventBus) {
        DR.register(modEventBus);
    }
}
