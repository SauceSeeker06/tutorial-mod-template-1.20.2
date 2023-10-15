package net.sauceseeker.tutorialmod.item

import net.fabricmc.fabric.api.item.v1.FabricItemSettings
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents
import net.minecraft.item.Item
import net.minecraft.item.ItemGroups
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.util.Identifier
import net.sauceseeker.tutorialmod.TutorialMod

object ModItems {

    val RUBY:Item = registerItem("ruby", Item(FabricItemSettings()))

    private fun addItemsToCreativeMenu(entries: FabricItemGroupEntries) {
        entries.add(RUBY)
    }
    private fun registerItem(name: String, item: Item): Item {
        return Registry.register(Registries.ITEM, Identifier(TutorialMod.MOD_ID, name), item)
    }

    fun registerModItems() {
        TutorialMod.logger.info("Register Mod Items for " + TutorialMod.MOD_ID)
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(ModItems::addItemsToCreativeMenu)
    }
}

