package owmii.powah.client;

import com.mojang.serialization.MapCodec;
import guideme.Guide;
import guideme.compiler.TagCompiler;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.RenderPassLayouts;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.RecipesReceivedEvent;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jspecify.annotations.Nullable;
import owmii.powah.Powah;
import owmii.powah.block.energizing.EnergizingOrbBlock;
import owmii.powah.block.energizing.EnergizingRecipe;
import owmii.powah.block.energizing.EnergizingRodBlock;
import owmii.powah.client.book.PowahTagCompiler;
import owmii.powah.client.handler.HudHandler;
import owmii.powah.client.handler.ReactorOverlayHandler;
import owmii.powah.client.model.PowahLayerDefinitions;
import owmii.powah.client.render.entity.EntityRenderer;
import owmii.powah.client.render.hud.BlockHudRenderer;
import owmii.powah.client.render.hud.EnergizingOrbHudRenderer;
import owmii.powah.client.render.hud.EnergizingRodHudRenderer;
import owmii.powah.client.render.hud.ItemHudRenderer;
import owmii.powah.client.render.tile.BlockEntityRenderers;
import owmii.powah.client.render.tile.ReactorItemRenderer;
import owmii.powah.client.screen.Screens;
import owmii.powah.item.PowahBookItem;
import owmii.powah.lib.client.util.RenderTypes;
import owmii.powah.recipe.Recipes;

@Mod(value = Powah.MOD_ID, dist = Dist.CLIENT)
public final class PowahClient {
    public static final List<RecipeHolder<EnergizingRecipe>> ENERGIZING_RECIPES = new ArrayList<>();

    private static final DeferredRegister<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> SPECIAL_MODEL_RENDERERS = DeferredRegister
            .create(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Powah.MOD_ID);

    public PowahClient(IEventBus modEventBus) {
        modEventBus.addListener(PowahLayerDefinitions::register);
        HudHandler.register(this);
        EntityRenderer.register(modEventBus);
        Screens.register(modEventBus);
        BlockEntityRenderers.register(modEventBus);
        SPECIAL_MODEL_RENDERERS.register(ReactorItemRenderer.ID.getPath(), () -> ReactorItemRenderer.Unbaked.MAP_CODEC);
        SPECIAL_MODEL_RENDERERS.register(modEventBus);
        modEventBus.addListener(this::registerRenderPipelines);

        NeoForge.EVENT_BUS.addListener(ReactorOverlayHandler::onSubmitCustomGeometry);
        NeoForge.EVENT_BUS.addListener((RecipesReceivedEvent event) -> {
            ENERGIZING_RECIPES.clear();
            ENERGIZING_RECIPES.addAll(event.getRecipeMap().byType(Recipes.ENERGIZING.get()));
        });
        NeoForge.EVENT_BUS.addListener((ClientPlayerNetworkEvent.LoggingOut _) -> ENERGIZING_RECIPES.clear());

        Guide.builder(PowahBookItem.GUIDE_ID)
                .defaultLanguage("en_us")
                .extension(TagCompiler.EXTENSION_POINT, new PowahTagCompiler())
                .build();
    }

    private void registerRenderPipelines(RegisterRenderPipelinesEvent event) {
        event.registerStaticPipeline(RenderTypes.REACTOR_OVERLAY, RenderPassLayouts.COLOR_DEPTH);
        event.registerStaticPipeline(RenderTypes.BLENDED_NO_DEPTH, RenderPassLayouts.COLOR_DEPTH);
    }

    private final EnergizingOrbHudRenderer energizingOrbHudRenderer = new EnergizingOrbHudRenderer();
    private final EnergizingRodHudRenderer energizingRodHudRenderer = new EnergizingRodHudRenderer();

    @Nullable
    public BlockHudRenderer getBlockHudRenderer(BlockState state) {
        if (state.getBlock() instanceof EnergizingOrbBlock) {
            return energizingOrbHudRenderer;
        } else if (state.getBlock() instanceof EnergizingRodBlock) {
            return energizingRodHudRenderer;
        }
        return null;
    }

    @Nullable
    public ItemHudRenderer getItemHudRenderer(ItemStack stack) {
        return null;
    }
}
