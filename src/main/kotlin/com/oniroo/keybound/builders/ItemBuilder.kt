package com.oniroo.keybound.builders

import com.oniroo.keybound.KeyBoundDSL
import org.bukkit.Material
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.ItemMeta
import org.bukkit.persistence.PersistentDataContainer
import org.bukkit.plugin.Plugin

@KeyBoundDSL @Suppress("unused")
class ItemBuilder(private val plugin: Plugin, material: Material) : Buildable<ItemStack> {
    override val target = ItemStack(material)
    override val container: PersistentDataContainer
        get() = target.itemMeta.persistentDataContainer

    fun meta(block: ItemMeta.() -> Unit) {
        val meta = target.itemMeta
        meta.block()
        target.itemMeta = meta
    }

    fun build(): ItemStack = target
}