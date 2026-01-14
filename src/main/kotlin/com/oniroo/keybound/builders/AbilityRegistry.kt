package com.oniroo.keybound.builders

import com.oniroo.keybound.KeyBoundDSL
import org.bukkit.NamespacedKey
import org.bukkit.entity.Player
import org.bukkit.event.Event
import org.bukkit.persistence.PersistentDataContainer
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.Plugin

@KeyBoundDSL @Suppress("unused")
object AbilityRegistry {
    private val abilities = mutableMapOf<String, (Player, Event) -> Unit>()

    fun register(key: String, handler: (Player, Event) -> Unit) {
        abilities[key] = handler
    }

    fun execute(key: String, player: Player, event: Event) {
        abilities[key]?.invoke(player, event)
    }

    fun from(container: PersistentDataContainer, plugin: Plugin): String? {
        return container.get(NamespacedKey(plugin, "ability"), PersistentDataType.STRING)
    }
}