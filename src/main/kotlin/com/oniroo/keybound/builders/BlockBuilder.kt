package com.oniroo.keybound.builders

import com.oniroo.keybound.KeyBoundDSL
import org.bukkit.NamespacedKey
import org.bukkit.block.Block
import org.bukkit.block.TileState
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.Plugin

@KeyBoundDSL
class BlockBuilder(private val plugin: Plugin, override val target: Block) : Buildable<Block> {
    private val state = target.state as TileState
    override val container = state.persistentDataContainer

    @Suppress("unused")
    fun ability(key: String) {
        container.set(NamespacedKey(plugin, "ability"), PersistentDataType.STRING, key)
    }

    fun string(key: String, value: String) {
        container.set(NamespacedKey(plugin, key), PersistentDataType.STRING, value)
    }

    fun int(key: String, value: Int) {
        container.set(NamespacedKey(plugin, key), PersistentDataType.INTEGER, value)
    }

    fun build() {
        state.update() // 반영 필수
    }
}

