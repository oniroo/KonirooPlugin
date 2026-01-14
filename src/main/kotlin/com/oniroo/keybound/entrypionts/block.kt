package com.oniroo.keybound.entrypionts

import com.oniroo.keybound.builders.BlockBuilder
import org.bukkit.block.Block
import org.bukkit.plugin.Plugin

@Suppress("unused")
fun block(plugin: Plugin, block: Block, blockDsl: BlockBuilder.() -> Unit) {
    val builder = BlockBuilder(plugin, block)
    builder.blockDsl()
    builder.build()
}