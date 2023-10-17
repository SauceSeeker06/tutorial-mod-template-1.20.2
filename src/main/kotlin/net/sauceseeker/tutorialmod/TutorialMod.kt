package net.sauceseeker.tutorialmod

import net.fabricmc.api.ModInitializer
import net.sauceseeker.tutorialmod.block.Modblock
import net.sauceseeker.tutorialmod.item.ModItemGroups
import net.sauceseeker.tutorialmod.item.ModItems
import org.slf4j.LoggerFactory

object TutorialMod : ModInitializer {
	val MOD_ID:String = "tutorialmod"
    val logger = LoggerFactory.getLogger(MOD_ID)

	override fun onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		ModItemGroups.registerItemGroups()

		ModItems.registerModItems()

		Modblock.registerModBlocks()
	}
}