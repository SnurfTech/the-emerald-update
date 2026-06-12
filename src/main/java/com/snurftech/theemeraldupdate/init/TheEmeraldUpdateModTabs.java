/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package com.snurftech.theemeraldupdate.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

import com.snurftech.theemeraldupdate.TheEmeraldUpdateMod;

@EventBusSubscriber
public class TheEmeraldUpdateModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TheEmeraldUpdateMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.COMBAT) {
			tabData.accept(TheEmeraldUpdateModItems.EMERALD_ARMOR_HELMET.get());
			tabData.accept(TheEmeraldUpdateModItems.EMERALD_ARMOR_CHESTPLATE.get());
			tabData.accept(TheEmeraldUpdateModItems.EMERALD_ARMOR_LEGGINGS.get());
			tabData.accept(TheEmeraldUpdateModItems.EMERALD_ARMOR_BOOTS.get());
			tabData.accept(TheEmeraldUpdateModItems.EMERALD_SWORD.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(TheEmeraldUpdateModItems.EMERALD_PICKAXE.get());
			tabData.accept(TheEmeraldUpdateModItems.EMERALD_AXE.get());
			tabData.accept(TheEmeraldUpdateModItems.EMERALD_HOE.get());
			tabData.accept(TheEmeraldUpdateModItems.EMERALD_SHOVEL.get());
		}
	}
}