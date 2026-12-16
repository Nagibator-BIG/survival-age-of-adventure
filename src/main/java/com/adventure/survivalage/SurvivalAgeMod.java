package com.adventure.survivalage;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.common.MinecraftForge;

@Mod(SurvivalAgeMod.MODID)
public class SurvivalAgeMod {
    public static final String MODID = "survival_age";

    public SurvivalAgeMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(bus);
        bus.addListener(this::addCreative);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(ModItems.RUBY_SWORD.get());
            event.accept(ModItems.AZURE_SWORD.get());
            event.accept(ModItems.MOONSTONE_SWORD.get());
            event.accept(ModItems.RUBY_HELMET.get());
            event.accept(ModItems.RUBY_CHESTPLATE.get());
            event.accept(ModItems.RUBY_LEGGINGS.get());
            event.accept(ModItems.RUBY_BOOTS.get());
        }
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.RAW_MOONSTONE.get());
            event.accept(ModItems.MOONSTONE_INGOT.get());
            event.accept(ModItems.RUBY.get());
            event.accept(ModItems.AZURE_CRYSTAL.get());
        }
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.EXPLORER_COMPASS.get());
        }
    }
}
