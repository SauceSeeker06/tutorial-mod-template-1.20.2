package net.sauceseeker.tutorialmod.block

import net.fabricmc.fabric.api.item.v1.FabricItemSettings
import net.fabricmc.fabric.api.`object`.builder.v1.block.FabricBlockSettings
import net.minecraft.block.AbstractBlock
import net.minecraft.block.Block
import net.minecraft.block.Blocks
import net.minecraft.block.MapColor
import net.minecraft.item.BlockItem
import net.minecraft.item.Item
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.sound.BlockSoundGroup
import net.minecraft.util.Identifier
import net.sauceseeker.tutorialmod.TutorialMod

object Modblock {
    val RUBY_BLOCK:Block = registerBlock("ruby_block", Block(AbstractBlock.Settings.create().mapColor(MapColor.BRIGHT_RED).requiresTool().strength(5.0f, 6.0f).sounds(BlockSoundGroup.METAL).solidBlock(Blocks::never)))


    private fun registerBlock(name: String, block: Block):Block {
        registerBlockItem(name, block)
        return Blocks.register(Identifier(TutorialMod.MOD_ID, name), block)
    }
    private fun registerBlockItem(name: String, block: Block):Item {
        return Registry.register(Registries.ITEM, Identifier(TutorialMod.MOD_ID, name), BlockItem(block, FabricItemSettings()))
    }

    fun registerModBlocks() {
        TutorialMod.logger.info("Registering ModBlocks for " + TutorialMod.MOD_ID)
    }
}