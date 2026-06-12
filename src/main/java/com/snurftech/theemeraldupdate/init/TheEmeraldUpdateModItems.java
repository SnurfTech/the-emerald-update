/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package com.snurftech.theemeraldupdate.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import java.util.function.Function;

import com.snurftech.theemeraldupdate.item.*;
import com.snurftech.theemeraldupdate.TheEmeraldUpdateMod;

public class TheEmeraldUpdateModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(TheEmeraldUpdateMod.MODID);
	public static final DeferredItem<Item> EMERALD_ARMOR_HELMET;
	public static final DeferredItem<Item> EMERALD_ARMOR_CHESTPLATE;
	public static final DeferredItem<Item> EMERALD_ARMOR_LEGGINGS;
	public static final DeferredItem<Item> EMERALD_ARMOR_BOOTS;
	public static final DeferredItem<Item> EMERALD_SWORD;
	public static final DeferredItem<Item> EMERALD_PICKAXE;
	public static final DeferredItem<Item> EMERALD_AXE;
	public static final DeferredItem<Item> EMERALD_HOE;
	public static final DeferredItem<Item> EMERALD_SHOVEL;
	static {
		EMERALD_ARMOR_HELMET = register("emerald_armor_helmet", EmeraldArmorItem.Helmet::new);
		EMERALD_ARMOR_CHESTPLATE = register("emerald_armor_chestplate", EmeraldArmorItem.Chestplate::new);
		EMERALD_ARMOR_LEGGINGS = register("emerald_armor_leggings", EmeraldArmorItem.Leggings::new);
		EMERALD_ARMOR_BOOTS = register("emerald_armor_boots", EmeraldArmorItem.Boots::new);
		EMERALD_SWORD = register("emerald_sword", EmeraldSwordItem::new);
		EMERALD_PICKAXE = register("emerald_pickaxe", EmeraldPickaxeItem::new);
		EMERALD_AXE = register("emerald_axe", EmeraldAxeItem::new);
		EMERALD_HOE = register("emerald_hoe", EmeraldHoeItem::new);
		EMERALD_SHOVEL = register("emerald_shovel", EmeraldShovelItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, new Item.Properties());
	}
}