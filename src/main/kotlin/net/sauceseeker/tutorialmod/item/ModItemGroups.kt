package net.sauceseeker.tutorialmod.item

import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider.Entries
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents
import net.minecraft.command.argument.ItemPredicateArgumentType.ItemStackPredicateArgument
import net.minecraft.item.ItemConvertible

import net.minecraft.item.ItemGroup
import net.minecraft.item.ItemStack
import net.minecraft.item.Items
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.text.Text
import net.minecraft.util.Identifier
import net.sauceseeker.tutorialmod.TutorialMod

object ModItemGroups {
    val RUBY_GROUP:ItemGroup = Registry.register(Registries.ITEM_GROUP, Identifier(TutorialMod.MOD_ID, "ruby"), FabricItemGroup.builder().displayName(
        Text.translatable("itemgroup.ruby")).icon { -> ItemStack(ModItems.RUBY)}.entries { displayContext, entries ->
        run {
            entries.add(ModItems.RUBY)
            entries.add(Items.DIAMOND)
        }
    }.build())

    fun registerItemGroups() {
        TutorialMod.logger.info("Registering Item Groups for " + TutorialMod.MOD_ID)
    }
}