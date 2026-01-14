package com.oniroo.keybound.entrypionts

import com.oniroo.keybound.KeyBoundDSL
import com.oniroo.keybound.builders.ItemBuilder
import org.bukkit.Material
import org.bukkit.inventory.ItemStack
import org.bukkit.plugin.Plugin

@KeyBoundDSL @Suppress("unused")
fun item(plugin: Plugin, material: Material, block: ItemBuilder.() -> Unit): ItemStack {
    val builder = ItemBuilder(plugin, material)
    builder.block()
    return builder.build()
}
