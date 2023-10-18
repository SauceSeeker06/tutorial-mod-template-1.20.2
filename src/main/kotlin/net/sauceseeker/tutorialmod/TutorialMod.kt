package net.sauceseeker.tutorialmod

import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.client.networking.v1.C2SPlayChannelEvents.Register
import net.fabricmc.fabric.api.item.v1.FabricItemSettings
import net.fabricmc.fabric.api.`object`.builder.v1.block.FabricBlockSettings
import net.minecraft.block.Block
import net.minecraft.item.BlockItem
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.util.Identifier
import net.sauceseeker.tutorialmod.block.Modblock
import net.sauceseeker.tutorialmod.item.ModItemGroups
import net.sauceseeker.tutorialmod.item.ModItems
import org.slf4j.LoggerFactory

object TutorialMod : ModInitializer {
	val MOD_ID:String = "tutorialmod"
    val logger = LoggerFactory.getLogger(MOD_ID)

	val TEST: Block = Block(FabricBlockSettings.create().strength(5.0f, 6.0f))

	override fun onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		ModItemGroups.registerItemGroups()

		ModItems.registerModItems()
		Modblock.registerModBlocks()

		Registry.register(Registries.BLOCK, Identifier(TutorialMod.MOD_ID, "TEST_BLOCK"), TEST)
		Registry.register(Registries.ITEM, Identifier(TutorialMod.MOD_ID, "TEST_BLOCK"), BlockItem(TEST, FabricItemSettings()))
	}
}