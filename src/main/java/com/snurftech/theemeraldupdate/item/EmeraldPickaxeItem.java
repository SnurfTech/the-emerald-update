package com.snurftech.theemeraldupdate.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

public class EmeraldPickaxeItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1210, 6.2f, 0, 13, TagKey.create(Registries.ITEM, ResourceLocation.parse("the_emerald_update:emerald_pickaxe_repair_items")));

	public EmeraldPickaxeItem(Item.Properties properties) {
		super(properties.pickaxe(TOOL_MATERIAL, 2.875f, -2.8f));
	}
}