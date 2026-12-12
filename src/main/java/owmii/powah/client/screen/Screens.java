package owmii.powah.client.screen;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import owmii.powah.Powah;
import owmii.powah.client.screen.container.CableScreen;
import owmii.powah.client.screen.container.DischargerScreen;
import owmii.powah.client.screen.container.EnderCellScreen;
import owmii.powah.client.screen.container.EnergyCellScreen;
import owmii.powah.client.screen.container.EnergyHopperScreen;
import owmii.powah.client.screen.container.FurnatorScreen;
import owmii.powah.client.screen.container.MagmatorScreen;
import owmii.powah.client.screen.container.PlayerTransmitterScreen;
import owmii.powah.client.screen.container.ReactorScreen;
import owmii.powah.client.screen.container.SolarScreen;
import owmii.powah.client.screen.container.ThermoScreen;
import owmii.powah.inventory.Containers;

public class Screens {
    private static final DependentDeferredRegister.MenuScreen DR = DependentDeferredRegister.createMenuScreens(Powah.MOD_ID);

    static {
        DR.registerScreen(Containers.ENERGY_CELL, EnergyCellScreen::new);
        DR.registerScreen(Containers.ENDER_CELL, EnderCellScreen::new);
        DR.registerScreen(Containers.FURNATOR, FurnatorScreen::new);
        DR.registerScreen(Containers.MAGMATOR, MagmatorScreen::new);
        DR.registerScreen(Containers.PLAYER_TRANSMITTER, PlayerTransmitterScreen::new);
        DR.registerScreen(Containers.ENERGY_HOPPER, EnergyHopperScreen::new);
        DR.registerScreen(Containers.CABLE, CableScreen::new);
        DR.registerScreen(Containers.REACTOR, ReactorScreen::new);
        DR.registerScreen(Containers.SOLAR, SolarScreen::new);
        DR.registerScreen(Containers.THERMO, ThermoScreen::new);
        DR.registerScreen(Containers.DISCHARGER, DischargerScreen::new);
    }

    public static void register(IEventBus modEventBus) {
        DR.register(modEventBus);
    }
}
