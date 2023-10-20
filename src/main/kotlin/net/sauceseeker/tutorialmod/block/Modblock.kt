package net.sauceseeker.tutorialmod.block

import net.fabricmc.fabric.api.item.v1.FabricItemSettings
import net.fabricmc.fabric.api.`object`.builder.v1.block.FabricBlockSettings
import net.minecraft.block.Block
import net.minecraft.block.Blocks
import net.minecraft.item.BlockItem
import net.minecraft.item.Item
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.util.Identifier
import net.sauceseeker.tutorialmod.TutorialMod

object Modblock {
    val RUBY_BLOCK:Block = registerBlock("ruby_block", Block(FabricBlockSettings.create().strength(5.0f, 6.0f)))
    private fun registerBlock(path: String, block: Block):Block {
        registerBlockItem(path, block)
        return Blocks.register(Identifier(TutorialMod.MOD_ID, path), block)
    }
    private fun registerBlockItem(path: String, block: Block):Item {
        return Registry.register(Registries.ITEM, Identifier(TutorialMod.MOD_ID, path), BlockItem(block, FabricItemSettings()))
    }
    fun registerModBlocks() {
        TutorialMod.logger.info("Registering ModBlocks for " + TutorialMod.MOD_ID)
    }
}