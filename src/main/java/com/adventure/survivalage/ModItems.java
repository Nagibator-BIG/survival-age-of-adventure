package com.adventure.survivalage;

import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, SurvivalAgeMod.MODID);

    public static final RegistryObject<Item> RAW_MOONSTONE = ITEMS.register("raw_moonstone",
        () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> MOONSTONE_INGOT = ITEMS.register("moonstone_ingot",
        () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RUBY = ITEMS.register("ruby",
        () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> AZURE_CRYSTAL = ITEMS.register("azure_crystal",
        () -> new Item(new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> RUBY_SWORD = ITEMS.register("ruby_sword",
        () -> new SwordItem(Tiers.DIAMOND, 4, -2.3F, new Item.Properties()));
    public static final RegistryObject<Item> AZURE_SWORD = ITEMS.register("azure_sword",
        () -> new SwordItem(Tiers.DIAMOND, 3, -1.8F, new Item.Properties().fireResistant()));
    public static final RegistryObject<Item> MOONSTONE_SWORD = ITEMS.register("moonstone_sword",
        () -> new SwordItem(Tiers.NETHERITE, 5, -2.4F, new Item.Properties().fireResistant()));

    public static final ArmorMaterial RUBY_ARMOR = new ArmorMaterial() {
        private final int[] durability = {13, 15, 16, 11};
        private final int[] defense = {3, 6, 8, 3};
        @Override public int getDurabilityForType(ArmorItem.Type type) { return durability[type.getSlot().getIndex()]; }
        @Override public int getDefenseForType(ArmorItem.Type type) { return defense[type.getSlot().getIndex()]; }
        @Override public int getEnchantmentValue() { return 18; }
        @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_DIAMOND; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(RUBY.get()); }
        @Override public String getName() { return SurvivalAgeMod.MODID + ":ruby"; }
        @Override public float getToughness() { return 2.0F; }
        @Override public float getKnockbackResistance() { return 0.05F; }
    };

    public static final RegistryObject<Item> RUBY_HELMET = ITEMS.register("ruby_helmet",
        () -> new ArmorItem(RUBY_ARMOR, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> RUBY_CHESTPLATE = ITEMS.register("ruby_chestplate",
        () -> new ArmorItem(RUBY_ARMOR, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> RUBY_LEGGINGS = ITEMS.register("ruby_leggings",
        () -> new ArmorItem(RUBY_ARMOR, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> RUBY_BOOTS = ITEMS.register("ruby_boots",
        () -> new ArmorItem(RUBY_ARMOR, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> EXPLORER_COMPASS = ITEMS.register("explorer_compass",
        () -> new CompassItem(new Item.Properties().stacksTo(1)));
}
