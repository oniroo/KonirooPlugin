package com.oniroo.keybound.builders

import com.oniroo.keybound.KeyBoundDSL
import org.bukkit.NamespacedKey
import org.bukkit.persistence.PersistentDataContainer
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.Plugin

@KeyBoundDSL
interface Buildable<T> {
    val target: T
    val container: PersistentDataContainer

    @Suppress("unused")
    fun ability(plugin: Plugin, key: String) {
        container.set(
            NamespacedKey(plugin, "ability"),
            PersistentDataType.STRING,
            key
        )
    }

    fun string(plugin: Plugin, key: String, value: String) {
        container.set(
            NamespacedKey(plugin, "string"),
            PersistentDataType.STRING,
            value
        )
    }

    fun int(plugin: Plugin, key: String, value: Int) {
        container.set(
            NamespacedKey(plugin, "int"),
            PersistentDataType.INTEGER,
            value
        )
    }
}